package com.expensesplitter.program.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import com.expensesplitter.program.entity.User;
import com.expensesplitter.program.repository.UserRepository;

public class UserService {
    

    @Autowired
    private UserRepository userRepository;

    public User createUser(User user) {
        return userRepository.save(user);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User getUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    public void deleteUser(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteUser'");
    }
    
}
