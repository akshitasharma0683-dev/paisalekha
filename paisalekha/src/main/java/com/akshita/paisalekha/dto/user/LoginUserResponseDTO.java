
package com.akshita.paisalekha.dto.user;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "Response payload after successful login")
public class LoginUserResponseDTO {

    @Schema(description = "JWT authentication token")
    private String token;

    @Schema(description = "Authentication scheme", example = "Bearer")
    private String tokenType = "Bearer";
}
