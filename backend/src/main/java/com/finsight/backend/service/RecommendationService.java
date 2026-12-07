package com.finsight.backend.service;

import com.finsight.backend.dto.recommendation.RecommendationResponse;

/**
 * Service contract for recommendations.
 */
public interface RecommendationService {

    /**
     * Generates and saves recommendations.
     */
    RecommendationResponse generateRecommendations(Long uploadHistoryId);

    /**
     * Returns saved recommendations.
     */
    RecommendationResponse getRecommendations(Long uploadHistoryId);
}
