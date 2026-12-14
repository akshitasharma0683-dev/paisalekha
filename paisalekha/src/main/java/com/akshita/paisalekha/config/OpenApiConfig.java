package com.akshita.paisalekha.config;

import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityScheme;

@Configuration
@OpenAPIDefinition(info = @Info(title = "PaisaLekha API", version = "1.0", 
        description = """
                PaisaLekha is a personal expense tracking application.

                Features:
                - User registration and authentication
                - Expense management
                - Expense tracking and categorization
                """))

                @SecurityScheme(
    name = "bearerAuth",
    type = SecuritySchemeType.HTTP,
    scheme = "bearer",
    bearerFormat = "JWT"
)


public class OpenApiConfig {
    
}
