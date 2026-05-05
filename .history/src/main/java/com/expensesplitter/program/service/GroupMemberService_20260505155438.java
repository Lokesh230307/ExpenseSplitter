package com.expensesplitter.program.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.expensesplitter.program.entity.GroupMember;

@Service
public class GroupMemberService {

    public List<GroupMember> getMembersByGroup(Long groupId) {
        throw new UnsupportedOperationException("Unimplemented method 'getMembersByGroup'");
    }

}
