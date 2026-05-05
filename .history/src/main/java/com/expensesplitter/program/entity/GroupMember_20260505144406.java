package com.expensesplitter.program.entity;

public class GroupMember {
    
}
@Entity
public class GroupMember {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private User user;

    @ManyToOne
    private Group group;

    private Double balance = 0.0; // track net balance

    // getters & setters
}