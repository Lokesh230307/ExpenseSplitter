package com.expensesplitter.program.repository;
import com.expensesplitter.program..entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface  UserRepository extends JpaRepository<User,Long>{
    
}
