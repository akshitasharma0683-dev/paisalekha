package com.akshita.paisalekha;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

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
import com.akshita.paisalekha.service.impl.ExpenseServiceImpl;

@ExtendWith(MockitoExtension.class)
public class ExpenseServiceImplTest {

    @Mock
    private ExpenseRepository expenseRepository;
    @Mock
    private UserRepository userRepository;
    @Mock
    private CategoryRepository categoryRepository;
    @Mock
    private ExpenseMapper expenseMapper;

    @InjectMocks
    private ExpenseServiceImpl expenseService;

    // TEST 1: everything is fine
    @Test
    void createExpense_validRequest_savesAndReturnsResponse() {

        // ARRANGE
        ExpenseRequestDTO request = new ExpenseRequestDTO();
        request.setCategoryId(201L);
        request.setAmount(3000d);
        request.setDescription("to merchant");
        request.setPaymentMethod("UPI");
        request.setExpenseDate(LocalDate.now());

        User user = new User(101L, "Akshita", "akshita@gmail.com", "akshita123", "USER", LocalDateTime.now());
        Category category = new Category(201L, user, "food", "dinner", LocalDateTime.now(), true);

        Expense expense = new Expense();
        expense.setPaymentMethod("UPI");
        expense.setExpenseDate(LocalDate.now());

        ExpenseResponseDTO response = new ExpenseResponseDTO();

        when(userRepository.findByUsername("Akshita")).thenReturn(user); // getUser()
        when(categoryRepository.findById(201L)).thenReturn(Optional.of(category)); // getValidCategory()
        when(expenseMapper.toEntity(request)).thenReturn(expense); // toEntity
        when(expenseRepository.save(expense)).thenReturn(expense); // save
        when(expenseMapper.toResponse(expense)).thenReturn(response); // toResponse

        // ACT
        ExpenseResponseDTO result = expenseService.createExpense(request, "Akshita");

        // ASSERT
        assertSame(response, result);
        assertSame(user, expense.getUser());
        assertSame(category, expense.getCategory());
        verify(expenseRepository).save(expense);
    }

    // TEST 2: user does not exist
    @Test
    void createExpense_userNotFound_throwsException() {

        ExpenseRequestDTO request = new ExpenseRequestDTO();
        request.setCategoryId(201L);

        when(userRepository.findByUsername("Ghost")).thenReturn(null);

        assertThrows(ResourceNotFoundException.class,
                () -> expenseService.createExpense(request, "Ghost"));

        verify(expenseRepository, never()).save(any());
    }

    // TEST 3: payment method is blank
    @Test
    void createExpense_blankPaymentMethod_throwsException() {

        ExpenseRequestDTO request = new ExpenseRequestDTO();
        request.setCategoryId(201L);

        User user = new User(101L, "Akshita", "akshita@gmail.com", "akshita123", "USER", LocalDateTime.now());
        Category category = new Category(201L, user, "food", "dinner", LocalDateTime.now(), true);

        Expense expense = new Expense();
        expense.setPaymentMethod(""); // this triggers the exception

        when(userRepository.findByUsername("Akshita")).thenReturn(user);
        when(categoryRepository.findById(201L)).thenReturn(Optional.of(category));
        when(expenseMapper.toEntity(request)).thenReturn(expense);

        assertThrows(InvalidRequestException.class,
                () -> expenseService.createExpense(request, "Akshita"));

        verify(expenseRepository, never()).save(any());
    }
}