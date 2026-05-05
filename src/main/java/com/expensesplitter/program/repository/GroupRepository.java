package com.expensesplitter.program.repository;
import com.expensesplitter.program.entity.Group;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GroupRepository extends JpaRepository<Group,Long>{
    
}
