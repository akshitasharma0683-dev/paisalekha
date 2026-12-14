package com.akshita.paisalekha.mapper;

import org.springframework.stereotype.Component;

import com.akshita.paisalekha.Entity.Income;
import com.akshita.paisalekha.dto.income.IncomeRequestDTO;
import com.akshita.paisalekha.dto.income.IncomeResponseDTO;

@Component
public class IncomeMapper {

    public Income toEntity(IncomeRequestDTO request) {

        Income income = new Income();

        income.setAmount(request.getAmount());
        income.setSource(request.getSource());
        income.setIncomeDate(request.getIncomeDate());

        return income;
    }

    public IncomeResponseDTO toResponse(Income income) {

        IncomeResponseDTO response = new IncomeResponseDTO();

        response.setIncomeId(income.getIncomeId());
        response.setAmount(income.getAmount());
        response.setSource(income.getSource());
        response.setIncomeDate(income.getIncomeDate());
        response.setCreatedAt(income.getCreatedAt());
        response.setUpdatedAt(income.getUpdatedAt());

        return response;
    }
}