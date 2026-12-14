
package com.akshita.paisalekha.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.akshita.paisalekha.dto.income.IncomeRequestDTO;
import com.akshita.paisalekha.dto.income.IncomeResponseDTO;
import com.akshita.paisalekha.service.IncomeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/income")
public class IncomeController {

        private final IncomeService incomeService;

        public IncomeController(IncomeService incomeService) {
                this.incomeService = incomeService;
        }

        // CREATE INCOME
        @PostMapping
        public ResponseEntity<IncomeResponseDTO> createIncome(
                        @Valid @RequestBody IncomeRequestDTO request,
                        Authentication authentication) {

                String username = authentication.getName();

                IncomeResponseDTO response = incomeService.createIncome(request, username);

                return ResponseEntity.status(HttpStatus.CREATED).body(response);
        }

        // GET USER INCOME
        @GetMapping
        public ResponseEntity<List<IncomeResponseDTO>> getIncome(
                        Authentication authentication) {

                String username = authentication.getName();

                List<IncomeResponseDTO> incomes = incomeService.getUserIncome(username);

                return ResponseEntity.ok(incomes);
        }

        // UPDATE INCOME
        @PutMapping("/{incomeId}")
        public ResponseEntity<IncomeResponseDTO> updateIncome(
                        @PathVariable Long incomeId,
                        @Valid @RequestBody IncomeRequestDTO request,
                        Authentication authentication) {

                String username = authentication.getName();

                IncomeResponseDTO response = incomeService.updateIncome(incomeId, request, username);

                return ResponseEntity.ok(response);
        }

        // DELETE INCOME
        @DeleteMapping("/{incomeId}")
        public ResponseEntity<Void> deleteIncome(
                        @PathVariable Long incomeId,
                        Authentication authentication) {

                String username = authentication.getName();

                incomeService.deleteIncome(incomeId, username);

                return ResponseEntity.noContent().build();
        }
}
