package com.finsight.backend.dto.subscription;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Response with the detected recurring payments and their monthly cost.
 */
@Getter
@Setter
@NoArgsConstructor
public class SubscriptionDetectionResponse {

    private int subscriptionCount;

    private BigDecimal estimatedMonthlySubscriptionCost;

    private BigDecimal estimatedYearlySubscriptionCost;

    private List<DetectedSubscription> subscriptions;


    @Getter
    @Setter
    @NoArgsConstructor
    public static class DetectedSubscription {

        private String merchant;

        private BigDecimal averageAmount;

        private String frequency;

        private int occurrences;

        private LocalDate firstTransactionDate;

        private LocalDate lastTransactionDate;

        private BigDecimal estimatedMonthlyCost;

        private BigDecimal estimatedYearlyCost;

        private double confidence;

        private List<LocalDate> transactionDates;
    }
}