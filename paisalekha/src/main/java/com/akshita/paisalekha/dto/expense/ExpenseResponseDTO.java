
package com.akshita.paisalekha.dto.expense;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ExpenseResponseDTO {

    private Long expenseId;

    private Long categoryId;

    private String categoryName;

    private Double amount;

    private String paymentMethod;

    private String description;

    private LocalDate expenseDate;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
