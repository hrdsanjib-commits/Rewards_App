package com.rewards.controller;

import com.rewards.model.RewardsSummary;
import com.rewards.service.RewardsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * REST controller exposing rewards endpoints.
 */
@RestController
@RequestMapping("/api/rewards")
public class RewardsController {

    private final RewardsService rewardsService;

    public RewardsController(RewardsService rewardsService) {
        this.rewardsService = rewardsService;
    }

    /**
     * Get rewards for all customers.
     * @return map of customerId to RewardsSummary
     */
    @GetMapping
    public ResponseEntity<Map<String, RewardsSummary>> getAllRewards() {
        return ResponseEntity.ok(rewardsService.calculateRewardsForAllCustomers());
    }

    /**
     * Get rewards for a single customer.
     * @param customerId customer id
     * @return rewards summary
     */
    @GetMapping("/{customerId}")
    public ResponseEntity<RewardsSummary> getCustomerRewards(@PathVariable String customerId) {
        return ResponseEntity.ok(rewardsService.calculateRewardsForCustomer(customerId));
    }
}
