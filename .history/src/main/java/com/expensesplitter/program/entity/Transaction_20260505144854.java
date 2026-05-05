package com.expensesplitter.program.entity;
import jakarta.p
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
@Entity
public class Transaction {

    @Id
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