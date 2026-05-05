package com.expensesplitter.program.entity;

import org.hibernate.annotations.DialectOverride;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
@Entity
public class Transaction {

    @Id
    @DialectOverride.GeneratedColumns(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private User fromUser;

    @ManyToOne
    private User toUser;

    private Double amount;

    private LocalDateTime createdAt = LocalDateTime.now();

    // getters & setters
}