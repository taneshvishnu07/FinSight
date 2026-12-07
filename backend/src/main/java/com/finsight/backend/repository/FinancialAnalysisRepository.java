package com.finsight.backend.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.finsight.backend.entity.FinancialAnalysis;
import com.finsight.backend.entity.FinancialProfile;

/**
 * Database access for saved analysis results.
 */
public interface FinancialAnalysisRepository extends JpaRepository<FinancialAnalysis, Long> {

    /**
     * Lists a profile's analyses, newest first.
     */
    List<FinancialAnalysis> findByFinancialProfileOrderByAnalysedAtDesc(
            FinancialProfile financialProfile);

    /**
     * Returns the newest analysis with the given status (the Dashboard uses COMPLETED).
     */
    Optional<FinancialAnalysis> findFirstByFinancialProfileAndStatusOrderByAnalysedAtDesc(
            FinancialProfile financialProfile,
            com.finsight.backend.enums.AnalysisStatus status);

    /**
     * Returns the newest analysis regardless of status.
     */
    Optional<FinancialAnalysis> findFirstByFinancialProfileOrderByAnalysedAtDesc(
            FinancialProfile financialProfile);

}