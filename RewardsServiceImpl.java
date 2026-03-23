package com.rewards.service.impl;

import com.rewards.exception.NotFoundException;
import com.rewards.model.RewardsSummary;
import com.rewards.model.Transaction;
import com.rewards.repository.InMemoryTransactionRepository;
import com.rewards.service.RewardsService;
import org.springframework.stereotype.Service;

import java.time.YearMonth;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * Implementation of RewardsService.
 */
@Service
public class RewardsServiceImpl implements RewardsService {

    private final InMemoryTransactionRepository repository;

    public RewardsServiceImpl(InMemoryTransactionRepository repository) {
        this.repository = repository;
    }

    @Override
    public Map<String, RewardsSummary> calculateRewardsForAllCustomers() {
        List<Transaction> all = repository.findAll();
        if (all.isEmpty()) {
            return Collections.emptyMap();
        }

        Map<String, List<Transaction>> byCustomer = all.stream()
                .collect(Collectors.groupingBy(Transaction::getCustomerId));

        return byCustomer.entrySet().stream()
                .collect(Collectors.toMap(Map.Entry::getKey,
                        e -> summarize(e.getValue())));
    }

    @Override
    public RewardsSummary calculateRewardsForCustomer(String customerId) {
        Objects.requireNonNull(customerId, "customerId must not be null");
        List<Transaction> transactions = repository.findByCustomerId(customerId);
        if (transactions.isEmpty()) {
            throw new NotFoundException("Customer not found or no transactions: " + customerId);
        }
        return summarize(transactions);
    }

    private RewardsSummary summarize(List<Transaction> transactions) {
        Map<String, Long> perMonth = transactions.stream()
                .collect(Collectors.groupingBy(t -> YearMonth.from(t.getDate()).toString(),
                        Collectors.summingLong(this::pointsForTransaction)));

        long total = perMonth.values().stream().mapToLong(Long::longValue).sum();
        return new RewardsSummary(perMonth, total);
    }

    /**
     * Calculate points for a single transaction.
     * Rules:
     * - 2 points for every dollar spent over $100
     * - 1 point for every dollar spent between $50 and $100
     *
     * @param t transaction
     * @return reward points
     */
    private long pointsForTransaction(Transaction t) {
        if (t.getAmount() == null) return 0L;
        long dollars = t.getAmount().longValue(); // treat whole dollar amounts
        if (dollars < 0) {
            throw new IllegalArgumentException("Transaction amount cannot be negative: " + dollars);
        }
        long points = 0L;
        if (dollars > 100) {
            points += (dollars - 100) * 2;
            points += 50; // for 50..100 -> 50 points (1 per dollar)
        } else if (dollars > 50) {
            points += (dollars - 50);
        }
        return points;
    }
}
