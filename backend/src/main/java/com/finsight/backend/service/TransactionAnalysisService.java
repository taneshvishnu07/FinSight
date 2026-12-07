package com.finsight.backend.service;

import com.finsight.backend.dto.analysis.TransactionAnalysisResponse;

/**
 * Service contract for the behaviour and totals analysis of an upload.
 */
public interface TransactionAnalysisService {

    /*
     * Run analysis for one uploaded transaction file.
     */
    /**
     * Runs the analysis and saves it.
     */
    TransactionAnalysisResponse analyseUpload(
            Long uploadHistoryId
    );

    /*
     * Get one analysis.
     */
    /**
     * Returns a saved analysis.
     */
    TransactionAnalysisResponse getAnalysisById(
            Long analysisId
    );

    /*
     * Get the latest analysis for the authenticated user.
     */
    /**
     * Returns the newest analysis of the user.
     */
    TransactionAnalysisResponse getLatestAnalysis();

}