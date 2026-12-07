package com.finsight.backend.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.finsight.backend.entity.AnalysisJob;
import com.finsight.backend.entity.UploadHistory;

/**
 * Database access for analysis jobs.
 */
public interface AnalysisJobRepository
        extends JpaRepository<AnalysisJob, Long> {

    /**
     * Lists the jobs of an upload, newest first.
     */
    List<AnalysisJob> findByUploadHistoryOrderByStartedAtDesc(
            UploadHistory uploadHistory
    );

    /**
     * Finds a job by id only if it belongs to the given upload.
     */
    Optional<AnalysisJob> findByIdAndUploadHistory(
            Long id,
            UploadHistory uploadHistory
    );
}