package org.myapp.expenseManager.dto;

import jakarta.validation.constraints.*;
import lombok.Data;
import org.myapp.expenseManager.entity.Expense;
import org.myapp.expenseManager.entity.ExpenseCategory;

import java.time.LocalDate;
@Data

public class ExpenseRequestDto {
    @NotBlank(message = "Description is required")
    @Size(max = 255, message = "Description cannot exceed 255 characters")
    private String description;

    @NotNull(message = "Amount is required")
    @Positive(message = "Amount must be positive")
    private Double amount;

    @NotNull(message = "Expense date is required")
    @PastOrPresent(message = "Expense date cannot be in the future")
    private LocalDate expenseDate;

    @NotNull(message = "Category is required")
    private ExpenseCategory category;
}



