package com.akshita.paisalekha.service;

import java.util.List;

import com.akshita.paisalekha.Entity.User;
import com.akshita.paisalekha.dto.category.CategoryRequestDTO;
import com.akshita.paisalekha.dto.category.CategoryResponseDTO;

public interface CategoryService {

    CategoryResponseDTO createCategory(CategoryRequestDTO request, String username);

    List<CategoryResponseDTO> getUserCategories(String username);

    CategoryResponseDTO updateCategory(
            Long categoryId,
            CategoryRequestDTO request,
            String username);

    void deleteCategory(Long categoryId, String username);

    void createDefaultCategories(User user);
}