package com.finsight.backend.repository;

import com.finsight.backend.entity.Transaction;
import com.finsight.backend.entity.UploadHistory;
import com.finsight.backend.entity.User;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

/**
 * Database access for transactions.
 */
public interface TransactionRepository
        extends JpaRepository<Transaction, Long> {


    // ============================================================
    // GET ALL TRANSACTIONS FOR USER
    // ============================================================

    /**
     * Lists a user's transactions, newest first.
     */
    List<Transaction> findByUserOrderByTransactionDateDesc(
            User user
    );


    // ============================================================
    // GET ONE TRANSACTION FOR USER
    // ============================================================

    /**
     * Finds a transaction by id only if it belongs to the user, which prevents access to other
     * users' data.
     */
    Optional<Transaction> findByIdAndUser(
            Long id,
            User user
    );


    // ============================================================
    // GET TRANSACTIONS BELONGING TO ONE UPLOAD
    // ============================================================

    List<Transaction>
    findByUploadHistoryAndUserOrderByTransactionDateDesc(
            UploadHistory uploadHistory,
            User user
    );
}