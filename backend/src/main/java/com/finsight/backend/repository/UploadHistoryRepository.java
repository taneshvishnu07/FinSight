package com.finsight.backend.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.finsight.backend.entity.FinancialProfile;
import com.finsight.backend.entity.UploadHistory;

/**
 * Database access for upload history.
 */
public interface UploadHistoryRepository
        extends JpaRepository<UploadHistory, Long> {

    /*
     * Find a specific upload belonging to a financial profile.
     */
    /**
     * Finds an upload by id only if it belongs to the profile.
     */
    Optional<UploadHistory> findByIdAndFinancialProfile(
            Long id,
            FinancialProfile financialProfile
    );

    /*
     * Find all uploads belonging to a financial profile,
     * newest upload first.
     */
    /**
     * Lists a profile's uploads, newest first.
     */
    List<UploadHistory> findByFinancialProfileOrderByUploadedAtDesc(
            FinancialProfile financialProfile
    );

    /*
     * Find the most recent upload belonging to a financial profile.
     */
    /**
     * Returns the profile's most recent upload.
     */
    Optional<UploadHistory> findTopByFinancialProfileOrderByUploadedAtDesc(
            FinancialProfile financialProfile
    );
}