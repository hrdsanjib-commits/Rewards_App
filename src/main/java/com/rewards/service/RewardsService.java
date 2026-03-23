package com.rewards.service;

import com.rewards.model.RewardsSummary;

import java.util.Map;

/**
 * Service interface for calculating reward points.
 */
public interface RewardsService {

    /**
     * Calculate rewards for all customers.
     * @return map of customerId to RewardsSummary
     */
    Map<String, RewardsSummary> calculateRewardsForAllCustomers();

    /**
     * Calculate rewards for a single customer.
     * @param customerId id of customer
     * @return rewards summary
     */
    RewardsSummary calculateRewardsForCustomer(String customerId);
}
