package org.myapp.expenseManager.service.impl;

import org.modelmapper.ModelMapper;
import org.myapp.expenseManager.dto.ExpenseRequestDto;
import org.myapp.expenseManager.dto.ExpenseResponseDto;
import org.myapp.expenseManager.entity.Expense;
import org.myapp.expenseManager.entity.User;
import org.myapp.expenseManager.exception.ResourceNotFoundException;
import org.myapp.expenseManager.repository.ExpenseRepository;
import org.myapp.expenseManager.repository.UserRepository;
import org.myapp.expenseManager.service.ExpenseService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

    @Service
    public class ExpenseServiceImpl implements ExpenseService {

        private final ExpenseRepository expenseRepository;
        private final UserRepository userRepository;
        private final ModelMapper modelMapper;

        public ExpenseServiceImpl(ExpenseRepository expenseRepository, UserRepository userRepository, ModelMapper modelMapper) {
            this.expenseRepository = expenseRepository;
            this.userRepository = userRepository;
            this.modelMapper = modelMapper;
        }

        @Override
        public ExpenseResponseDto createExpense(Long userId, ExpenseRequestDto expenseRequestDto) {
            User user = userRepository.findById(userId)
                    .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + userId));

            Expense expense = modelMapper.map(expenseRequestDto, Expense.class);
            expense.setUser(user);
            Expense savedExpense = expenseRepository.save(expense);

            return modelMapper.map(savedExpense, ExpenseResponseDto.class);
        }

        @Override
        public List<ExpenseResponseDto> getAllExpenses() {
            return expenseRepository.findAll()
                    .stream()
                    .map(expense -> modelMapper.map(expense, ExpenseResponseDto.class))
                    .collect(Collectors.toList());
        }

        @Override
        public ExpenseResponseDto getExpenseById(Long id) {
            Expense expense = expenseRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Expense not found with ID: " + id));
            return modelMapper.map(expense, ExpenseResponseDto.class);
        }

        @Override
        public ExpenseResponseDto updateExpense(Long id, ExpenseRequestDto expenseRequestDto) {
            Expense expense = expenseRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Expense not found with ID: " + id));

            expense.setDescription(expenseRequestDto.getDescription());
            expense.setAmount(expenseRequestDto.getAmount());
            expense.setExpenseDate(expenseRequestDto.getExpenseDate());
           expense.setCategory(expenseRequestDto.getCategory());

            Expense updatedExpense = expenseRepository.save(expense);
            return modelMapper.map(updatedExpense, ExpenseResponseDto.class);
        }

        @Override
        public void deleteExpense(Long id) {
            if (!expenseRepository.existsById(id)) {
                throw new ResourceNotFoundException("Expense not found with ID: " + id);
            }
            expenseRepository.deleteById(id);
        }
    }



