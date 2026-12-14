
package com.akshita.paisalekha.dto.user;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "Request payload for user login")
public class LoginUserRequestDTO {

	@NotBlank(message = "Username is required")
	@Schema(description = "Username of the registered user", example = "akshita123", requiredMode = Schema.RequiredMode.REQUIRED)
	private String username;

	@NotBlank(message = "Password is required")
	@Size(max = 100, message = "Password cannot exceed 100 characters")
	@Schema(description = "Password of the registered user", example = "ExamplePassword123", requiredMode = Schema.RequiredMode.REQUIRED, accessMode = Schema.AccessMode.WRITE_ONLY)
	private String password;
}
