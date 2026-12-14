package com.akshita.paisalekha.service;

import java.util.List;

import com.akshita.paisalekha.dto.income.IncomeRequestDTO;
import com.akshita.paisalekha.dto.income.IncomeResponseDTO;

public interface IncomeService {

    IncomeResponseDTO createIncome(
            IncomeRequestDTO request, String username);

    List<IncomeResponseDTO> getUserIncome(String username);

    IncomeResponseDTO updateIncome(
            Long incomeId, IncomeRequestDTO request, String username);

    void deleteIncome(Long incomeId, String username);
}