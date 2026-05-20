package models;


import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record Settlement(UUID id, UUID groupId, User createdBy,
                         BigDecimal amount, Instant createdAt,
                         User from, User to, Action action, Status status) implements Transaction {}