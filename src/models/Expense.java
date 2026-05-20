package models;

import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

public record Expense(UUID id, UUID groupId, User createdBy,
                      BigDecimal amount, Instant createdAt,
                      Set<User> payers, Set<User> participants,
                      Map<User,BigDecimal> split, Action action, Status status) implements Transaction {

    public Expense editExpense(Expense old, Expense newParams) {
        // 1. reverse(old.split)   on balance graph     // undo old contribution
        // 2. newSplit = strategy.computeSplit(newParams)
        // 3. newExpense = new Expense(..., newSplit)
        // 4. apply(newSplit)      on balance graph     // apply new contribution
        // 5. ledger.append(newExpense)                 // old entry stays, never deleted
        return new Expense();
    }
}
