package com.finsight.backend.service;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.finsight.backend.dto.response.UploadResponse;
import com.finsight.backend.dto.transaction.TransactionResponse;

/**
 * Service contract for CSV uploads.
 */
public interface UploadService {

    /**
     * Validates and imports a CSV file.
     */
    UploadResponse uploadTransactions(
            MultipartFile file
    );

    /**
     * Lists the user's uploads.
     */
    List<UploadResponse> getMyUploads();

    /**
     * Returns one upload.
     */
    UploadResponse getUploadById(
            Long uploadId
    );

    /**
     * Returns the transactions of an upload.
     */
    List<TransactionResponse> getTransactionsByUpload(
            Long uploadId
    );
}