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
    private  ExpenseRepository expenseRepository;

    @Autowired
    private GroupMemberRepository groupMemberRepository;

    public Expense addExpense(Expense expense){

        Expense saved=expenseRepository.save(expense);

        List<GroupMember> members =groupMemberRepository.findAll();

        double splitAmount = expense.getAmount() / members.size();

        for(GroupMember member:members){
            if(member.getUser().getId().equals(expense.getPaidBy().getId())){
                member.setBalance(
                    member.getBalance()+(expense.getAmount()-splitAmount)
                );
            }else{
                member.setBalance(
                    member.getBalance() - splitAmount
                );
                groupMemberRepository.save(member);
            }
            
        }
        return saved;


    }

    
}
