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

    public Transaction createTransaction(Transaction t) {

        Transaction saved = repo.save(t);

        // OPTIONAL: Update balances after payment
        List<GroupMember> members = groupMemberRepository.findAll();

        for (GroupMember gm : members) {

            if (gm.getUser().getId().equals(t.getFromUser().getId())) {
                gm.setBalance(gm.getBalance() + t.getAmount());
            }

            if (gm.getUser().getId().equals(t.getToUser().getId())) {
                gm.setBalance(gm.getBalance() - t.getAmount());
            }
        }

        return saved;
    }

    public List<Transaction> getAllTransactions() {
        return repo.findAll();
    }
}