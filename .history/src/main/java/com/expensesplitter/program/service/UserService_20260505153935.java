package com.expensesplitter.program.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import com.expensesplitter.program.entity.User;
import com.expensesplitter.program.repository.GroupRepository;
import com.expensesplitter.program.repository.UserRepository;

public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository){
        this.userRepository=userRepository;
    }

    @Autowired
    private GroupRepository groupRepository;

    public User createUser(User user) {
        return userRepository.save(user);
    }

    public List<Group> getAllGroups() {
        return groupRepository.findAll();
    }

    public Group getGroupById(Long id) {
        return groupRepository.findById(id).orElse(null);
    }
    
}
