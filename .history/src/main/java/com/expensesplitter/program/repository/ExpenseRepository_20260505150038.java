package com.expensesplitter.program.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.expensesplitter.program.;;
public interface ExpenseRepository extends JpaRepository<Expense,Long>{
    
}
