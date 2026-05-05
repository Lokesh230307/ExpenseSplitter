package com.expensesplitter.program.entity;

import jakarta.persistence.Entity;
@Entity
public class Transaction {

    @I
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private User fromUser;

    @ManyToOne
    private User toUser;

    private Double amount;

    private LocalDateTime createdAt = LocalDateTime.now();

    // getters & setters
}