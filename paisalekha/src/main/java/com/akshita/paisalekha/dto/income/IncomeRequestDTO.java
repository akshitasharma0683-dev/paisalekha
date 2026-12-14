
package com.akshita.paisalekha.dto.income;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class IncomeRequestDTO {

    @NotNull(message = "Income amount is required")
    @Positive(message = "Income amount must be greater than zero")
    private Double amount;

    @NotBlank(message = "Income source is required")
    @Size(max = 100, message = "Income source cannot exceed 100 characters")
    private String source;

    private LocalDate incomeDate;
}
