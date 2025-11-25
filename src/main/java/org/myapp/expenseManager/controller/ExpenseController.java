package org.myapp.expenseManager.controller;

import jakarta.validation.Valid;
import org.myapp.expenseManager.dto.ExpenseRequestDto;
import org.myapp.expenseManager.dto.ExpenseResponseDto;
import org.myapp.expenseManager.service.ExpenseService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

    @RestController
    @RequestMapping("/api/expenses")
    public class ExpenseController {

        private final ExpenseService expenseService;

        public ExpenseController(ExpenseService expenseService) {
            this.expenseService = expenseService;
        }

        @PostMapping("/user/{userId}")
        public ResponseEntity<ExpenseResponseDto> createExpense(
                @PathVariable Long userId,
                @Valid @RequestBody ExpenseRequestDto expenseRequestDto) {

            ExpenseResponseDto createdExpense = expenseService.createExpense(userId, expenseRequestDto);
            return new ResponseEntity<>(createdExpense, HttpStatus.CREATED);
        }


        @GetMapping
        public ResponseEntity<List<ExpenseResponseDto>> getAllExpenses() {
            return ResponseEntity.ok(expenseService.getAllExpenses());
        }


        @GetMapping("/{id}")
        public ResponseEntity<ExpenseResponseDto> getExpenseById(@PathVariable Long id) {
            return ResponseEntity.ok(expenseService.getExpenseById(id));
        }


        @PutMapping("/{id}")
        public ResponseEntity<ExpenseResponseDto> updateExpense(
                @PathVariable Long id,
                @Valid @RequestBody ExpenseRequestDto expenseRequestDto) {

            ExpenseResponseDto updated = expenseService.updateExpense(id, expenseRequestDto);
            return ResponseEntity.ok(updated);
        }


        @DeleteMapping("/{id}")
        public ResponseEntity<String> deleteExpense(@PathVariable Long id) {
            expenseService.deleteExpense(id);
            return ResponseEntity.ok("Expense deleted successfully");
        }
    }


