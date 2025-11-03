package com.example.expense_tracker.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data; // From Lombok
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * This is our main data model.
 * The @Entity annotation tells JPA to create a table named 'expense' for this class.
 * The @Data annotation from Lombok automatically creates getters, setters, toString(), etc.
 */
@Entity
@Data
public class Expense {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private LocalDate date;
    
    private String category;
    
    private String subCategory;
    
    private String description;
    
    private BigDecimal amount;

}
