package com.expensesplitter.program.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.expensesplitter.program.entity.Transaction;
import com.expensesplitter.program.repository.GroupMemberRepository;
import com.expensesplitter.program.repository.TransactionRepository;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository repo;

    @Autowired
    private GroupMemberRepository groupMemberRepository;


    public List<Transaction> getAllTransactions() {
        return repo.findAll();
    }
}