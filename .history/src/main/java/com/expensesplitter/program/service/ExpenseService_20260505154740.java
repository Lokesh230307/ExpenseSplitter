package com.expensesplitter.program.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.expensesplitter.program.repository.*;
import com.expensesplitter.program.entity.Expense;
import com.expensesplitter.program.entity.GroupMember;
@Service
public class ExpenseService {

    @Autowired
    private ExpenseRepository expenseRepository;

    @Autowired
    private groupMemberService groupMemberService;

    public Expense addExpense(Expense expense) {

        Expense saved = expenseRepository.save(expense);

        Long groupId = expense.getGroup().getId();

        List<GroupMember> members =
                groupMemberService.getMembersByGroup(groupId);

        double splitAmount = expense.getAmount() / members.size();

        for (GroupMember member : members) {

            if (member.getUser().getId()
                    .equals(expense.getPaidBy().getId())) {

                member.setBalance(
                        member.getBalance() + (expense.getAmount() - splitAmount)
                );

            } else {
                member.setBalance(
                        member.getBalance() - splitAmount
                );
            }
        }

        return saved;
    }

    public List<Expense> getAllExpenses() {
        return expenseRepository.findAll();
    }
}