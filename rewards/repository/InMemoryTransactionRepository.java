package com.rewards.repository;

import com.rewards.model.Transaction;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Simple in-memory repository for transactions used for demo and tests.
 */
@Repository
public class InMemoryTransactionRepository {

    private final List<Transaction> transactions = Collections.synchronizedList(new ArrayList<>());

    /**
     * Save a transaction to the repository.
     * @param tx transaction to save
     */
    public void save(Transaction tx) {
        transactions.add(tx);
    }

    /**
     * Return all transactions.
     * @return list of transactions
     */
    public List<Transaction> findAll() {
        synchronized (transactions) {
            return new ArrayList<>(transactions);
        }
    }

    /**
     * Find transactions by customer id.
     * @param customerId customer id
     * @return list of transactions for the customer
     */
    public List<Transaction> findByCustomerId(String customerId) {
        synchronized (transactions) {
            return transactions.stream()
                    .filter(t -> t.getCustomerId().equals(customerId))
                    .collect(Collectors.toList());
        }
    }
}
