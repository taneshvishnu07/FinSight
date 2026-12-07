package com.finsight.backend.service;

import com.finsight.backend.dto.subscription.SubscriptionDetectionResponse;

/**
 * Service contract for recurring-payment detection.
 */
public interface SubscriptionDetectionService {

    /**
     * Detects recurring payments.
     */
    SubscriptionDetectionResponse detectSubscriptions();

}