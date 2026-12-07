package com.finsight.backend.service;

import com.finsight.backend.dto.transaction.TransactionCreateRequest;
import com.finsight.backend.dto.transaction.TransactionResponse;
import com.finsight.backend.dto.transaction.TransactionUpdateRequest;

import java.util.List;

/**
 * Service contract for managing individual transactions.
 */
public interface TransactionService {

    /**
     * Adds a transaction.
     */
    TransactionResponse createTransaction(
            TransactionCreateRequest request
    );

    /**
     * Lists the user's transactions.
     */
    List<TransactionResponse> getMyTransactions();

    /**
     * Returns one transaction.
     */
    TransactionResponse getTransactionById(
            Long transactionId
    );

    /**
     * Edits a transaction.
     */
    TransactionResponse updateTransaction(
            Long transactionId,
            TransactionUpdateRequest request
    );

    /**
     * Deletes a transaction.
     */
    void deleteTransaction(
            Long transactionId
    );
}

