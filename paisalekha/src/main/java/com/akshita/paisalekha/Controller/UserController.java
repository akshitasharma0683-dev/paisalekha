package com.akshita.paisalekha.Controller;

import com.akshita.paisalekha.dto.user.LoginUserRequestDTO;
import com.akshita.paisalekha.dto.user.LoginUserResponseDTO;
import com.akshita.paisalekha.dto.user.RegisterRequest;
import com.akshita.paisalekha.dto.user.UpdateUserRequestDTO;
import com.akshita.paisalekha.dto.user.UserResponse;
import com.akshita.paisalekha.service.UserService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@Tag(name = "Authentication", description = "APIs for user registration and login")

public class UserController {

	private final UserService userService;

	public UserController(UserService userService) {
		this.userService = userService;
	}

	@PostMapping("/register")
	public ResponseEntity<UserResponse> registerUser(
			@Valid @RequestBody RegisterRequest request) {

		UserResponse response = userService.registerUser(request);

		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}

	/*
	 * @Operation(summary = "Delete authenticated user account")
	 * 
	 * @SecurityRequirement(name = "bearerAuth")
	 * 
	 * @DeleteMapping
	 * public ResponseEntity<Void> deleteUser(
	 * Authentication authentication) {
	 * 
	 * String username = authentication.getName();
	 * 
	 * userService.deleteUser(username);
	 * 
	 * return ResponseEntity.noContent().build();
	 * }
	 * 
	 */

	@PostMapping("/login")
	public ResponseEntity<LoginUserResponseDTO> login(
			@Valid @RequestBody LoginUserRequestDTO request) {

		LoginUserResponseDTO response = userService.loginUser(request);

		return ResponseEntity.ok(response);
	}

	@PutMapping
	@Operation(summary = "Update user account")
	@SecurityRequirement(name = "bearerAuth")
	public ResponseEntity<UserResponse> updateUser(
			@Valid @RequestBody UpdateUserRequestDTO request,
			Authentication authentication) {

		UserResponse response = userService.updateUser(
				authentication.getName(),
				request);

		return ResponseEntity.ok(response);
	}
}
