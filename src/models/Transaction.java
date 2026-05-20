package models;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public sealed interface Transaction permits Expense, Settlement {
    UUID id();
    UUID groupId();
    User createdBy();
    BigDecimal amount();
    Instant createdAt();
    Action action();
    Status status();
}