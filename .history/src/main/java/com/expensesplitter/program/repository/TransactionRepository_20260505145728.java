package com.expensesplitter.program.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.expensesplitter.program.entity.Transaction;

public interface  TransactionRepository extends JpaRepository<Transaction, Object>{
    
}
