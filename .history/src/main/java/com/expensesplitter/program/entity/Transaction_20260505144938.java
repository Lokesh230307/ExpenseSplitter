package com.expensesplitter.program.entity;
import jakarta.persistence.*;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
@Entity
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private User fromUser;

    @ManyToOne
    private User toUser;

    private Double amount;

    private LocalDateTime createdAt = LocalDateTime.now();

    // getters & setters
}


public interface UserRepository extends JpaRepository<User, Long> {}

public interface GroupRepository extends JpaRepository<Group, Long> {}

public interface GroupMemberRepository extends JpaRepository<GroupMember, Long> {}

public interface ExpenseRepository extends JpaRepository<Expense, Long> {}

public interface TransactionRepository extends JpaRepository<Transaction, Long> {}



@Service
public class ExpenseService {

    @Autowired
    private ExpenseRepository expenseRepository;

    @Autowired
    private GroupMemberRepository groupMemberRepository;

    public Expense addExpense(Expense expense) {

        Expense saved = expenseRepository.save(expense);

        List<GroupMember> members =
                groupMemberRepository.findAll();

        double splitAmount = expense.getAmount() / members.size();

        for (GroupMember member : members) {
            if (member.getUser().getId()
                    .equals(expense.getPaidBy().getId())) {

                member.setBalance(
                    member.getBalance() + (expense.getAmount() - splitAmount)
                );

            } else {
                member.setBalance(
                    member.getBalance() - splitAmount
                );
            }

            groupMemberRepository.save(member);
        }

        return saved;
    }
}




@RestController
@RequestMapping("/api/expenses")
@CrossOrigin("*")
public class ExpenseController {

    @Autowired
    private ExpenseService expenseService;

    @PostMapping
    public Expense addExpense(@RequestBody Expense expense) {
        return expenseService.addExpense(expense);
    }

    @GetMapping
    public List<Expense> getAll() {
        return expenseService.getAllExpenses();
    }
}