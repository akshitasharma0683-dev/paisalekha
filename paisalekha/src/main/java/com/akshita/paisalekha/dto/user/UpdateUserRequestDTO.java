package com.akshita.paisalekha.dto.user;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "Request to update user email or password")
public class UpdateUserRequestDTO {

    @Email(message = "Please provide a valid email address")
    @Schema(description = "New email address")
    private String email;

    @Size(max = 100, message = "Password cannot exceed 100 characters")
    @Schema(description = "Current password")
    private String currentPassword;

    @Size(max = 100, message = "Password cannot exceed 100 characters")
    @Schema(description = "Confirm current password")
    private String confirmCurrentPassword;

    @Size(min = 8, max = 100, message = "New password must be between 8 and 100 characters")
    @Schema(description = "New password")
    private String newPassword;
}