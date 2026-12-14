
package com.akshita.paisalekha.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.akshita.paisalekha.Entity.User;
import com.akshita.paisalekha.Repository.CategoryRepository;
import com.akshita.paisalekha.Repository.ExpenseRepository;
import com.akshita.paisalekha.Repository.IncomeRepository;
import com.akshita.paisalekha.Repository.UserRepository;
import com.akshita.paisalekha.dto.DashboardResponse;
import com.akshita.paisalekha.dto.expense.ExpenseResponseDTO;
import com.akshita.paisalekha.mapper.ExpenseMapper;
import com.akshita.paisalekha.service.DashboardService;
import com.akshita.paisalekha.exception.ResourceNotFoundException;

@Service
@Transactional(readOnly = true)
public class DashboardServiceImpl implements DashboardService {

    private final IncomeRepository incomeRepository;
    private final ExpenseRepository expenseRepository;
    private final CategoryRepository categoryRepository;
    private final UserRepository userRepository;
    private final ExpenseMapper expenseMapper;

    public DashboardServiceImpl(
            IncomeRepository incomeRepository,
            ExpenseRepository expenseRepository,
            CategoryRepository categoryRepository,
            UserRepository userRepository,
            ExpenseMapper expenseMapper) {

        this.incomeRepository = incomeRepository;
        this.expenseRepository = expenseRepository;
        this.categoryRepository = categoryRepository;
        this.userRepository = userRepository;
        this.expenseMapper = expenseMapper;
    }

    @Override
    public DashboardResponse getDashboard(String username) {

        User user = userRepository.findByUsername(username);

        if (user == null) {
            throw new ResourceNotFoundException("User not found");
        }

        Double totalExpense = expenseRepository.getTotalExpenseByUser(user);

        if (totalExpense == null) {
            totalExpense = 0.0;
        }

        Double totalIncome = incomeRepository.getTotalIncomeByUser(user);

        if (totalIncome == null) {
            totalIncome = 0.0;
        }

        Double balance = totalIncome - totalExpense;

        Long expenseCount = expenseRepository.countByUser(user);

        Long totalCategories = categoryRepository.countByUser(user);

        List<ExpenseResponseDTO> recentExpenses = expenseRepository.findTop5ByUserOrderByExpenseDateDesc(user)
                .stream()
                .map(expenseMapper::toResponse)
                .toList();

        DashboardResponse response = new DashboardResponse();

        response.setTotalExpense(totalExpense);
        response.setTotalIncome(totalIncome);
        response.setBalance(balance);
        response.setExpenseCount(expenseCount);
        response.setTotalCategories(totalCategories);
        response.setRecentExpenses(recentExpenses);

        return response;
    }
}
