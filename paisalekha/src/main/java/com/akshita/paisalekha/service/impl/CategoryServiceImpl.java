
package com.akshita.paisalekha.service.impl;

import java.util.DuplicateFormatFlagsException;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.akshita.paisalekha.Entity.Category;
import com.akshita.paisalekha.Entity.User;
import com.akshita.paisalekha.Repository.CategoryRepository;
import com.akshita.paisalekha.Repository.UserRepository;
import com.akshita.paisalekha.dto.category.CategoryRequestDTO;
import com.akshita.paisalekha.dto.category.CategoryResponseDTO;
import com.akshita.paisalekha.exception.DuplicateResouceException;
import com.akshita.paisalekha.exception.DuplicateResouceException;
import com.akshita.paisalekha.exception.InvalidRequestException;
import com.akshita.paisalekha.exception.ResourceNotFoundException;
import com.akshita.paisalekha.mapper.CategoryMapper;
import com.akshita.paisalekha.service.CategoryService;

@Service
@Transactional
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final UserRepository userRepository;
    private final CategoryMapper categoryMapper;

    public CategoryServiceImpl(
            CategoryRepository categoryRepository,
            UserRepository userRepository,
            CategoryMapper categoryMapper) {

        this.categoryRepository = categoryRepository;
        this.userRepository = userRepository;
        this.categoryMapper = categoryMapper;
    }

    // CREATE CATEGORY
    @Override
    public CategoryResponseDTO createCategory(
            CategoryRequestDTO request, String username) {

        User user = getUser(username);

        String name = request.getName().trim();

        if (categoryRepository.existsByUserAndNameIgnoreCase(user, name)) {
            throw new DuplicateResouceException(
                    "Category already exists for this user");
        }

        Category category = categoryMapper.toEntity(request);

        category.setName(name);
        category.setUser(user);
        category.setIsDefault(false);

        Category savedCategory = categoryRepository.save(category);

        return categoryMapper.toResponse(savedCategory);
    }

    // GET ALL USER CATEGORIES
    @Override
    @Transactional(readOnly = true)
    public List<CategoryResponseDTO> getUserCategories(String username) {

        User user = getUser(username);

        return categoryRepository.findByUser(user)
                .stream()
                .map(categoryMapper::toResponse)
                .toList();
    }

    // UPDATE CATEGORY
    @Override
    public CategoryResponseDTO updateCategory(
            Long categoryId,
            CategoryRequestDTO request,
            String username) {

        User user = getUser(username);

        Category existingCategory = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));

        checkOwnership(existingCategory, user);

        if (Boolean.TRUE.equals(existingCategory.getIsDefault())) {
            throw new InvalidRequestException(
                    "Default categories cannot be updated");
        }

        String name = request.getName().trim();

        if (categoryRepository.existsByUserAndNameIgnoreCaseAndCategoryIdNot(
                user, name, categoryId)) {

            throw new DuplicateFormatFlagsException(
                    "Category with this name already exists");
        }

        existingCategory.setName(name);
        existingCategory.setDescription(request.getDescription());

        Category updatedCategory = categoryRepository.save(existingCategory);

        return categoryMapper.toResponse(updatedCategory);
    }

    // DELETE CATEGORY
    @Override
    public void deleteCategory(Long categoryId, String username) {

        User user = getUser(username);

        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));

        checkOwnership(category, user);

        if (Boolean.TRUE.equals(category.getIsDefault())) {
            throw new InvalidRequestException(
                    "Default categories cannot be deleted");
        }

        categoryRepository.delete(category);
    }

    // CREATE DEFAULT CATEGORIES
    @Override
    public void createDefaultCategories(User user) {

        List<String> categories = List.of(
                "Food",
                "Travel",
                "Bills",
                "Shopping",
                "Entertainment",
                "Healthcare",
                "Education",
                "Salary",
                "Investment",
                "Miscellaneous");

        for (String name : categories) {

            if (categoryRepository.existsByUserAndNameIgnoreCase(user, name)) {
                continue;
            }

            Category category = new Category();

            category.setName(name);
            category.setDescription("Default category");
            category.setUser(user);
            category.setIsDefault(true);

            categoryRepository.save(category);
        }
    }

    // FIND USER
    private User getUser(String username) {

        User user = userRepository.findByUsername(username);

        if (user == null) {
            throw new ResourceNotFoundException("User not found");
        }

        return user;
    }

    // CHECK CATEGORY OWNERSHIP
    private void checkOwnership(Category category, User user) {

        if (!category.getUser().getUserId().equals(user.getUserId())) {
            throw new InvalidRequestException(
                    "You are not authorized to access this category");
        }
    }
}
