package com.finsight.backend.service;

import com.finsight.backend.dto.orchestrator.FinancialAnalysisOrchestratorResponse;

/**
 * Service contract for running the complete analysis pipeline on one upload.
 */
public interface FinancialAnalysisOrchestratorService {

    FinancialAnalysisOrchestratorResponse
            runFinancialAnalysis(
                    Long uploadHistoryId
            );
}