
package com.akshita.paisalekha.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.akshita.paisalekha.dto.category.CategoryRequestDTO;
import com.akshita.paisalekha.dto.category.CategoryResponseDTO;
import com.akshita.paisalekha.service.CategoryService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/categories")
public class CategoryController {

	private final CategoryService categoryService;

	public CategoryController(CategoryService categoryService) {
		this.categoryService = categoryService;
	}

	// CREATE CATEGORY
	@PostMapping
	public ResponseEntity<CategoryResponseDTO> createCategory(
			@Valid @RequestBody CategoryRequestDTO request,
			Authentication authentication) {

		String username = authentication.getName();

		CategoryResponseDTO response = categoryService.createCategory(request, username);

		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}

	// GET ALL CATEGORIES
	@GetMapping
	public ResponseEntity<List<CategoryResponseDTO>> getCategories(
			Authentication authentication) {

		String username = authentication.getName();

		List<CategoryResponseDTO> categories = categoryService.getUserCategories(username);

		return ResponseEntity.ok(categories);
	}

	// DELETE CATEGORY
	@DeleteMapping("/{categoryId}")
	public ResponseEntity<Void> deleteCategory(
			@PathVariable Long categoryId,
			Authentication authentication) {

		String username = authentication.getName();

		categoryService.deleteCategory(categoryId, username);

		return ResponseEntity.noContent().build();
	}
}
