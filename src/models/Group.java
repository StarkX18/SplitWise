package models;

import lombok.Builder;
import lombok.Getter;

import java.util.*;

@Getter
@Builder
public class Group {
    public UUID id;
    public String name;
    public final Set<User> users = new HashSet<>();
    public final List<Transaction> transactions = new ArrayList<>();
    public final BalanceSheet balanceSheet;

    public boolean addUsers(List<User> users) {
        return this.users.addAll(users);
    }
    public boolean removeUsers(List<User> users){
        return this.users.removeAll(users);
    }
    public boolean addExpense(Expense expense) {
        return transactions.add(expense);
    }
    public boolean removeExpense(Expense expense){
        return transactions.remove(expense);
    }
    public boolean settleExpense(User from, User to){return false;}
}
