package com.finsight.backend.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.finsight.backend.entity.FinancialAnalysis;
import com.finsight.backend.entity.SpendingAlert;

/**
 * Database access for alerts.
 */
public interface SpendingAlertRepository extends JpaRepository<SpendingAlert, Long> {

    /**
     * Lists the alerts of one analysis.
     */
    List<SpendingAlert> findByFinancialAnalysis(
            FinancialAnalysis financialAnalysis);

    /**
     * Finds an alert by id only if it belongs to the given analysis.
     */
    Optional<SpendingAlert> findByIdAndFinancialAnalysis(
            Long id,
            FinancialAnalysis financialAnalysis);

}