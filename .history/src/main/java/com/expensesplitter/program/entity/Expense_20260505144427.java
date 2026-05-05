package com.expensesplitter.program.entity;

public class Expense {
    
}
@Entity
public class Expense {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String description;
    private Double amount;

    @ManyToOne
    private User paidBy;

    @ManyToOne
    private Group group;

    private LocalDateTime createdAt = LocalDateTime.now();

    // getters & setters
}