
package com.akshita.paisalekha.service.impl;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.akshita.paisalekha.Entity.Category;
import com.akshita.paisalekha.Entity.Expense;
import com.akshita.paisalekha.Entity.User;
import com.akshita.paisalekha.Repository.CategoryRepository;
import com.akshita.paisalekha.Repository.ExpenseRepository;
import com.akshita.paisalekha.Repository.UserRepository;
import com.akshita.paisalekha.dto.expense.ExpenseRequestDTO;
import com.akshita.paisalekha.dto.expense.ExpenseResponseDTO;
import com.akshita.paisalekha.exception.InvalidRequestException;
import com.akshita.paisalekha.exception.ResourceNotFoundException;
import com.akshita.paisalekha.mapper.ExpenseMapper;
import com.akshita.paisalekha.service.ExpenseService;

@Service
@Transactional
public class ExpenseServiceImpl implements ExpenseService {

    private final ExpenseRepository expenseRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;
    private final ExpenseMapper expenseMapper;

    public ExpenseServiceImpl(
            ExpenseRepository expenseRepository,
            UserRepository userRepository,
            CategoryRepository categoryRepository,
            ExpenseMapper expenseMapper) {

        this.expenseRepository = expenseRepository;
        this.userRepository = userRepository;
        this.categoryRepository = categoryRepository;
        this.expenseMapper = expenseMapper;
    }

    // CREATE EXPENSE
    @Override
    public ExpenseResponseDTO createExpense(
            ExpenseRequestDTO request, String username) {

        User user = getUser(username);
        Category category = getValidCategory(request.getCategoryId(), user);

        Expense expense = expenseMapper.toEntity(request);

        expense.setUser(user);
        expense.setCategory(category);

        if (expense.getPaymentMethod() == null
                || expense.getPaymentMethod().isBlank()) {
            throw new InvalidRequestException("Payment method is required");
        }

        if (expense.getExpenseDate() == null) {
            expense.setExpenseDate(LocalDate.now());
        }

        Expense savedExpense = expenseRepository.save(expense);

        return expenseMapper.toResponse(savedExpense);
    }

    // GET USER EXPENSES
    @Override
    @Transactional(readOnly = true)
    public List<ExpenseResponseDTO> getUserExpenses(String username) {

        User user = getUser(username);

        return expenseRepository.findByUser(user)
                .stream()
                .map(expenseMapper::toResponse)
                .toList();
    }

    // UPDATE EXPENSE
    @Override
    public ExpenseResponseDTO updateExpense(
            Long expenseId,
            ExpenseRequestDTO request,
            String username) {

        User user = getUser(username);

        Expense existingExpense = expenseRepository.findById(expenseId)
                .orElseThrow(() -> new ResourceNotFoundException("Expense not found"));

        checkOwnership(existingExpense, user);

        Category category = getValidCategory(request.getCategoryId(), user);

        existingExpense.setAmount(request.getAmount());
        existingExpense.setPaymentMethod(request.getPaymentMethod());
        existingExpense.setDescription(request.getDescription());
        existingExpense.setCategory(category);

        if (request.getExpenseDate() != null) {
            existingExpense.setExpenseDate(request.getExpenseDate());
        }

        Expense updatedExpense = expenseRepository.save(existingExpense);

        return expenseMapper.toResponse(updatedExpense);
    }

    // DELETE EXPENSE
    @Override
    public void deleteExpense(Long expenseId, String username) {

        User user = getUser(username);

        Expense expense = expenseRepository.findById(expenseId)
                .orElseThrow(() -> new ResourceNotFoundException("Expense not found"));

        checkOwnership(expense, user);

        expenseRepository.delete(expense);
    }

    // WEEKLY EXPENSE
    @Override
    @Transactional(readOnly = true)
    public Double getWeeklyExpense(String username) {

        User user = getUser(username);

        LocalDate sevenDaysAgo = LocalDate.now().minusDays(7);

        return expenseRepository.findByUser(user)
                .stream()
                .filter(expense -> expense.getExpenseDate() != null
                        && !expense.getExpenseDate().isBefore(sevenDaysAgo))
                .mapToDouble(Expense::getAmount)
                .sum();
    }

    // MONTHLY EXPENSE
    @Override
    @Transactional(readOnly = true)
    public Double getMonthlyExpense(String username) {

        User user = getUser(username);

        LocalDate thirtyDaysAgo = LocalDate.now().minusDays(30);

        return expenseRepository.findByUser(user)
                .stream()
                .filter(expense -> expense.getExpenseDate() != null
                        && !expense.getExpenseDate().isBefore(thirtyDaysAgo))
                .mapToDouble(Expense::getAmount)
                .sum();
    }

    // FIND USER
    private User getUser(String username) {

        User user = userRepository.findByUsername(username);

        if (user == null) {
            throw new ResourceNotFoundException("User not found");
        }

        return user;
    }

    // VALIDATE CATEGORY
    private Category getValidCategory(Long categoryId, User user) {

        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));

        if (!category.getUser().getUserId().equals(user.getUserId())) {
            throw new InvalidRequestException(
                    "Category does not belong to logged-in user");
        }

        return category;
    }

    // CHECK EXPENSE OWNERSHIP
    private void checkOwnership(Expense expense, User user) {

        if (!expense.getUser().getUserId().equals(user.getUserId())) {
            throw new InvalidRequestException(
                    "You are not authorized to access this expense");
        }
    }
}
