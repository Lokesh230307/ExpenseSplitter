package com.expensesplitter.program.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import com.expensesplitter.program.entity.User;
import com.expensesplitter.program.repository.GroupRepository;
import com.expensesplitter.program.repository.UserRepository;

public class UserService {
    

    @Autowired
    private GroupRepository groupRepository;

    public User createUser(User user) {
        return userRepository.save(user);
    }

    public List<User> getAllGroups() {
        return userRepository.findAll();
    }

    public User getGroupById(Long id) {
        return userRepository.findById(id).orElse(null);
    }
    
}
