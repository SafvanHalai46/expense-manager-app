package org.myapp.expenseManager.service;

import org.myapp.expenseManager.dto.ExpenseRequestDto;
import org.myapp.expenseManager.dto.ExpenseResponseDto;
import java.util.List;

    public interface ExpenseService {

        ExpenseResponseDto createExpense(Long userId, ExpenseRequestDto expenseRequestDto);

        List<ExpenseResponseDto> getAllExpenses();

        ExpenseResponseDto getExpenseById(Long id);

        ExpenseResponseDto updateExpense(Long id, ExpenseRequestDto expenseRequestDto);

        void deleteExpense(Long id);
    }


