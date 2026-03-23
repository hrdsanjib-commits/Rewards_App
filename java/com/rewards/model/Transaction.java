package com.rewards.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;
import java.util.UUID;

/**
 * Domain model representing a purchase transaction.
 */
public class Transaction {

    private final String id;
    private final String customerId;
    private final LocalDate date;
    private final BigDecimal amount;

    /**
     * Create a new Transaction.
     *
     * @param customerId the customer identifier
     * @param date the date of purchase
     * @param amount the transaction amount
     */
    public Transaction(String customerId, LocalDate date, BigDecimal amount) {
        this.id = UUID.randomUUID().toString();
        this.customerId = customerId;
        this.date = date;
        this.amount = amount;
    }

    public String getId() { return id; }

    public String getCustomerId() { return customerId; }

    public LocalDate getDate() { return date; }

    public BigDecimal getAmount() { return amount; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Transaction that = (Transaction) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
