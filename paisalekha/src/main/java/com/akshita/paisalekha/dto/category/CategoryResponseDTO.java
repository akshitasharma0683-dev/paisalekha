package com.akshita.paisalekha.dto.category;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CategoryResponseDTO {

    private Long categoryId;

    private String name;

    private String description;

    private Boolean isDefault;

    private LocalDateTime createdAt;
}