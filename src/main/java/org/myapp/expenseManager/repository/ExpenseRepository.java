package org.myapp.expenseManager.repository;

import org.myapp.expenseManager.entity.Expense;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExpenseRepository extends JpaRepository<Expense,Long> {
}
