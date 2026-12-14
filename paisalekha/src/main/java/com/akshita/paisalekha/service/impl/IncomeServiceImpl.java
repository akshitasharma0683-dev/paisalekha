
package com.akshita.paisalekha.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.akshita.paisalekha.Entity.Income;
import com.akshita.paisalekha.Entity.User;
import com.akshita.paisalekha.Repository.IncomeRepository;
import com.akshita.paisalekha.Repository.UserRepository;
import com.akshita.paisalekha.dto.income.IncomeRequestDTO;
import com.akshita.paisalekha.dto.income.IncomeResponseDTO;
import com.akshita.paisalekha.exception.InvalidRequestException;
import com.akshita.paisalekha.exception.ResourceNotFoundException;
import com.akshita.paisalekha.mapper.IncomeMapper;
import com.akshita.paisalekha.service.IncomeService;

@Service
@Transactional
public class IncomeServiceImpl implements IncomeService {

    private final IncomeRepository incomeRepository;
    private final UserRepository userRepository;
    private final IncomeMapper incomeMapper;

    public IncomeServiceImpl(
            IncomeRepository incomeRepository,
            UserRepository userRepository,
            IncomeMapper incomeMapper) {

        this.incomeRepository = incomeRepository;
        this.userRepository = userRepository;
        this.incomeMapper = incomeMapper;
    }

    // CREATE INCOME
    @Override
    public IncomeResponseDTO createIncome(
            IncomeRequestDTO request, String username) {

        User user = getUser(username);

        Income income = incomeMapper.toEntity(request);

        income.setUser(user);

        Income savedIncome = incomeRepository.save(income);

        return incomeMapper.toResponse(savedIncome);
    }

    // GET USER INCOME
    @Override
    @Transactional(readOnly = true)
    public List<IncomeResponseDTO> getUserIncome(String username) {

        User user = getUser(username);

        return incomeRepository.findByUser(user)
                .stream()
                .map(incomeMapper::toResponse)
                .toList();
    }

    // UPDATE INCOME
    @Override
    public IncomeResponseDTO updateIncome(
            Long incomeId,
            IncomeRequestDTO request,
            String username) {

        User user = getUser(username);

        Income existingIncome = incomeRepository.findById(incomeId)
                .orElseThrow(() -> new ResourceNotFoundException("Income not found"));

        checkOwnership(existingIncome, user);

        existingIncome.setAmount(request.getAmount());
        existingIncome.setSource(request.getSource());

        if (request.getIncomeDate() != null) {
            existingIncome.setIncomeDate(request.getIncomeDate());
        }

        Income updatedIncome = incomeRepository.save(existingIncome);

        return incomeMapper.toResponse(updatedIncome);
    }

    // DELETE INCOME
    @Override
    public void deleteIncome(Long incomeId, String username) {

        User user = getUser(username);

        Income income = incomeRepository.findById(incomeId)
                .orElseThrow(() -> new ResourceNotFoundException("Income not found"));

        checkOwnership(income, user);

        incomeRepository.delete(income);
    }

    // FIND USER
    private User getUser(String username) {

        User user = userRepository.findByUsername(username);

        if (user == null) {
            throw new ResourceNotFoundException("User not found");
        }

        return user;
    }

    // CHECK OWNERSHIP
    private void checkOwnership(Income income, User user) {

        if (!income.getUser().getUserId().equals(user.getUserId())) {
            throw new InvalidRequestException(
                    "You are not authorized to access this income record");
        }
    }
}
