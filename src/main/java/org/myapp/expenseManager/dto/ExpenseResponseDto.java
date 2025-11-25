package org.myapp.expenseManager.dto;

import lombok.Data;
import org.myapp.expenseManager.entity.ExpenseCategory;

import java.time.LocalDate;

@Data
public class ExpenseResponseDto {
        private Long id;
        private String description;
        private Double amount;
        private LocalDate expenseDate;
        private ExpenseCategory category;
        private Long userId;
    }


