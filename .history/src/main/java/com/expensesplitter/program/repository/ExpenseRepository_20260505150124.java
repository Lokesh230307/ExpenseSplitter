package com.expensesplitter.program.repository;
import com.expensesplitter.program.entity.GroupMember;
import org.springframework.data.jpa.repository.JpaRepository;
import com.expensesplitter.program.Expense;
public interface ExpenseRepository extends JpaRepository<Expense,Long>{
    
}
