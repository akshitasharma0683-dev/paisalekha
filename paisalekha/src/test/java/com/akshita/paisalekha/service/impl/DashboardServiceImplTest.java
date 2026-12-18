
package com.akshita.paisalekha.service.impl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.akshita.paisalekha.Entity.Expense;
import com.akshita.paisalekha.Entity.User;
import com.akshita.paisalekha.Repository.CategoryRepository;
import com.akshita.paisalekha.Repository.ExpenseRepository;
import com.akshita.paisalekha.Repository.IncomeRepository;
import com.akshita.paisalekha.Repository.UserRepository;
import com.akshita.paisalekha.dto.DashboardResponse;
import com.akshita.paisalekha.dto.expense.ExpenseResponseDTO;
import com.akshita.paisalekha.exception.ResourceNotFoundException;
import com.akshita.paisalekha.mapper.ExpenseMapper;

@ExtendWith(MockitoExtension.class)
class DashboardServiceImplTest {

    @Mock
    private IncomeRepository incomeRepository;

    @Mock
    private ExpenseRepository expenseRepository;

    @Mock
    private CategoryRepository categoryRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private ExpenseMapper expenseMapper;

    @InjectMocks
    private DashboardServiceImpl dashboardService;

    // TEST 1: Successful dashboard calculation

    @Test
    void shouldReturnDashboardSuccessfully() {

        // Arrange

        User user = new User();
        user.setUsername("Akshita");

        when(userRepository.findByUsername("Akshita"))
                .thenReturn(user);

        when(expenseRepository.getTotalExpenseByUser(user))
                .thenReturn(1200.0);

        when(incomeRepository.getTotalIncomeByUser(user))
                .thenReturn(5000.0);

        when(expenseRepository.countByUser(user))
                .thenReturn(3L);

        when(categoryRepository.countByUser(user))
                .thenReturn(10L);

        Expense expense = new Expense();

        ExpenseResponseDTO expenseDTO = new ExpenseResponseDTO();

        when(expenseRepository
                .findTop5ByUserOrderByExpenseDateDesc(user))
                .thenReturn(List.of(expense));

        when(expenseMapper.toResponse(expense))
                .thenReturn(expenseDTO);

        // Act

        DashboardResponse response = dashboardService.getDashboard("Akshita");

        // Assert

        assertNotNull(response);

        assertEquals(5000.0, response.getTotalIncome());
        assertEquals(1200.0, response.getTotalExpense());
        assertEquals(3800.0, response.getBalance());

        assertEquals(10L, response.getTotalCategories());
        assertEquals(3L, response.getExpenseCount());

        assertEquals(1, response.getRecentExpenses().size());
        assertSame(expenseDTO, response.getRecentExpenses().get(0));

        verify(userRepository).findByUsername("Akshita");
        verify(expenseRepository).getTotalExpenseByUser(user);
        verify(incomeRepository).getTotalIncomeByUser(user);
    }

    // TEST 2: Dashboard when user has no financial records

    @Test
    void shouldReturnZeroWhenNoFinancialRecordsExist() {

        // Arrange

        User user = new User();
        user.setUsername("Akshita");

        when(userRepository.findByUsername("Akshita"))
                .thenReturn(user);

        when(expenseRepository.getTotalExpenseByUser(user))
                .thenReturn(null);

        when(incomeRepository.getTotalIncomeByUser(user))
                .thenReturn(null);

        when(expenseRepository.countByUser(user))
                .thenReturn(0L);

        when(categoryRepository.countByUser(user))
                .thenReturn(10L);

        when(expenseRepository
                .findTop5ByUserOrderByExpenseDateDesc(user))
                .thenReturn(List.of());

        // Act

        DashboardResponse response = dashboardService.getDashboard("Akshita");

        // Assert

        assertNotNull(response);

        assertEquals(0.0, response.getTotalIncome());
        assertEquals(0.0, response.getTotalExpense());
        assertEquals(0.0, response.getBalance());

        assertEquals(0L, response.getExpenseCount());
        assertEquals(10L, response.getTotalCategories());

        assertTrue(response.getRecentExpenses().isEmpty());

        verify(expenseMapper, never()).toResponse(any());
    }

    // TEST 3: User does not exist

    @Test
    void shouldThrowExceptionWhenUserDoesNotExist() {

        // Arrange

        when(userRepository.findByUsername("Unknown"))
                .thenReturn(null);

        // Act and Assert

        assertThrows(
                ResourceNotFoundException.class,
                () -> dashboardService.getDashboard("Unknown"));

        verify(expenseRepository, never())
                .getTotalExpenseByUser(any());

        verify(incomeRepository, never())
                .getTotalIncomeByUser(any());
    }
}
