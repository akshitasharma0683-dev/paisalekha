
package com.akshita.paisalekha.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.akshita.paisalekha.dto.expense.ExpenseRequestDTO;
import com.akshita.paisalekha.dto.expense.ExpenseResponseDTO;
import com.akshita.paisalekha.service.ExpenseService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/expenses")
public class ExpenseController {

        private final ExpenseService expenseService;

        public ExpenseController(ExpenseService expenseService) {
                this.expenseService = expenseService;
        }

        // CREATE EXPENSE
        @PostMapping
        public ResponseEntity<ExpenseResponseDTO> createExpense(
                        @Valid @RequestBody ExpenseRequestDTO request,
                        Authentication authentication) {

                String username = authentication.getName();

                ExpenseResponseDTO response = expenseService.createExpense(request, username);

                return ResponseEntity.status(HttpStatus.CREATED).body(response);
        }

        // GET ALL USER EXPENSES
        @GetMapping
        public ResponseEntity<List<ExpenseResponseDTO>> getUserExpenses(
                        Authentication authentication) {

                String username = authentication.getName();

                return ResponseEntity.ok(
                                expenseService.getUserExpenses(username));
        }

        // UPDATE EXPENSE
        @PutMapping("/{expenseId}")
        public ResponseEntity<ExpenseResponseDTO> updateExpense(
                        @PathVariable Long expenseId,
                        @Valid @RequestBody ExpenseRequestDTO request,
                        Authentication authentication) {

                String username = authentication.getName();

                ExpenseResponseDTO response = expenseService.updateExpense(expenseId, request, username);

                return ResponseEntity.ok(response);
        }

        // DELETE EXPENSE
        @DeleteMapping("/{expenseId}")
        public ResponseEntity<Void> deleteExpense(
                        @PathVariable Long expenseId,
                        Authentication authentication) {

                String username = authentication.getName();

                expenseService.deleteExpense(expenseId, username);

                return ResponseEntity.noContent().build();
        }

        // WEEKLY EXPENSE
        @GetMapping("/weekly")
        public ResponseEntity<Double> getWeeklyExpense(
                        Authentication authentication) {

                String username = authentication.getName();

                return ResponseEntity.ok(
                                expenseService.getWeeklyExpense(username));
        }

        // MONTHLY EXPENSE
        @GetMapping("/monthly")
        public ResponseEntity<Double> getMonthlyExpense(
                        Authentication authentication) {

                String username = authentication.getName();

                return ResponseEntity.ok(
                                expenseService.getMonthlyExpense(username));
        }
}
