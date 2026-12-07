package com.finsight.backend.service;

import com.finsight.backend.dto.classification.ClassificationResponse;

/**
 * Service contract for transaction classification.
 */
public interface TransactionClassificationService {

    /**
     * Classifies the transactions of an upload.
     */
    ClassificationResponse classifyUpload(Long uploadHistoryId);
}
