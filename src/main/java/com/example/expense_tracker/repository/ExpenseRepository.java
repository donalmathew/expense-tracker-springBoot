package com.example.expense_tracker.repository;

import com.example.expense_tracker.model.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * This interface is all we need for database operations.
 * By extending JpaRepository, Spring Data JPA automatically provides
 * methods like save(), findById(), findAll(), deleteById(), etc.
 * We don't need to write any SQL!
 */
@Repository
public interface ExpenseRepository extends JpaRepository<Expense, Long> {
    
    // You can add custom queries here later, e.g.:
    // List<Expense> findByCategory(String category);
}
