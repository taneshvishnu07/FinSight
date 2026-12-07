package com.finsight.backend.service;

import com.finsight.backend.dto.insight.FinancialInsightResponse;

/**
 * Service contract for the financial health overview and priority insights.
 */
public interface FinancialInsightService {

    /**
     * Builds the insights for the logged-in user.
     */
    FinancialInsightResponse generateInsights();

}