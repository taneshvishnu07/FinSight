package com.finsight.backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.finsight.backend.entity.FinancialAnalysis;
import com.finsight.backend.entity.Recommendation;

/**
 * Database access for recommendations.
 */
public interface RecommendationRepository extends JpaRepository<Recommendation, Long> {

    /**
     * Lists the recommendations of one analysis.
     */
    List<Recommendation> findByFinancialAnalysis(
            FinancialAnalysis financialAnalysis);

}