package com.akshita.paisalekha.mapper;

import org.springframework.stereotype.Component;

import com.akshita.paisalekha.Entity.Category;
import com.akshita.paisalekha.dto.category.CategoryRequestDTO;
import com.akshita.paisalekha.dto.category.CategoryResponseDTO;

@Component
public class CategoryMapper {

    public Category toEntity(CategoryRequestDTO request) {

        Category category = new Category();

        category.setName(request.getName());
        category.setDescription(request.getDescription());

        return category;
    }

    public CategoryResponseDTO toResponse(Category category) {

        CategoryResponseDTO response = new CategoryResponseDTO();

        response.setCategoryId(category.getCategoryId());
        response.setName(category.getName());
        response.setDescription(category.getDescription());
        response.setIsDefault(category.getIsDefault());
        response.setCreatedAt(category.getCreatedAt());

        return response;
    }
}