package com.rewards.model;

import java.util.Map;

/**
 * DTO that holds rewards per month and total points for a customer.
 */
public class RewardsSummary {

    private final Map<String, Long> pointsPerMonth;
    private final long totalPoints;

    /**
     * Construct a summary.
     *
     * @param pointsPerMonth map of month (YYYY-MM) to points
     * @param totalPoints total points across months
     */
    public RewardsSummary(Map<String, Long> pointsPerMonth, long totalPoints) {
        this.pointsPerMonth = pointsPerMonth;
        this.totalPoints = totalPoints;
    }

    public Map<String, Long> getPointsPerMonth() { return pointsPerMonth; }

    public long getTotalPoints() { return totalPoints; }
}
