package com.akshita.paisalekha.dto.income;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class IncomeResponseDTO {

    private Long incomeId;

    private Double amount;

    private String source;

    private LocalDate incomeDate;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}