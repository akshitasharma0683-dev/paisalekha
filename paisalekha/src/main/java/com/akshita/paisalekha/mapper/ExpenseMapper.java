
package com.akshita.paisalekha.mapper;

import org.springframework.stereotype.Component;

import com.akshita.paisalekha.Entity.Expense;
import com.akshita.paisalekha.dto.expense.ExpenseRequestDTO;
import com.akshita.paisalekha.dto.expense.ExpenseResponseDTO;

@Component
public class ExpenseMapper {

    public Expense toEntity(ExpenseRequestDTO request) {

        Expense expense = new Expense();

        expense.setAmount(request.getAmount());
        expense.setPaymentMethod(request.getPaymentMethod());
        expense.setDescription(request.getDescription());
        expense.setExpenseDate(request.getExpenseDate());

        return expense;
    }

    public ExpenseResponseDTO toResponse(Expense expense) {

        ExpenseResponseDTO response = new ExpenseResponseDTO();

        response.setExpenseId(expense.getExpenseId());

        response.setCategoryId(
                expense.getCategory().getCategoryId());

        response.setCategoryName(
                expense.getCategory().getName());

        response.setAmount(expense.getAmount());
        response.setPaymentMethod(expense.getPaymentMethod());
        response.setDescription(expense.getDescription());
        response.setExpenseDate(expense.getExpenseDate());
        response.setCreatedAt(expense.getCreatedAt());
        response.setUpdatedAt(expense.getUpdatedAt());

        return response;
    }
}
