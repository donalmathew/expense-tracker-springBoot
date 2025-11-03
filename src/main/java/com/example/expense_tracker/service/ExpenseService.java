package com.example.expense_tracker.service;

import java.util.List;
import java.util.Optional;

import com.example.expense_tracker.model.Expense;

public interface ExpenseService {
	List<Expense> getAllExpenses();
	Optional<Expense> getExpenseById(Long id);
	Expense createExpense(Expense expense);
	Optional<Expense> updateExpense(Long id, Expense expenseDetails); 
    boolean deleteExpense(Long id);
}
