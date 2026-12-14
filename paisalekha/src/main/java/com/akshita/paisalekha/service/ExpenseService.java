
package com.akshita.paisalekha.service;

import java.util.List;

import com.akshita.paisalekha.dto.expense.ExpenseRequestDTO;
import com.akshita.paisalekha.dto.expense.ExpenseResponseDTO;

public interface ExpenseService {

    ExpenseResponseDTO createExpense(
            ExpenseRequestDTO request, String username);

    List<ExpenseResponseDTO> getUserExpenses(String username);

    ExpenseResponseDTO updateExpense(
            Long expenseId, ExpenseRequestDTO request, String username);

    void deleteExpense(Long expenseId, String username);

    Double getWeeklyExpense(String username);

    Double getMonthlyExpense(String username);
}
