package com.finsight.backend.service;

import com.finsight.backend.dto.anomaly.AnomalyDetectionResponse;

/**
 * Service contract for unusual-spending detection.
 */
public interface UnusualSpendingDetectionService {

    /**
     * Detects unusual transactions in an upload.
     */
    AnomalyDetectionResponse detectAnomalies(Long uploadHistoryId);
}