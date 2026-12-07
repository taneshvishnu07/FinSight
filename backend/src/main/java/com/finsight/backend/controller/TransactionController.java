package com.finsight.backend.controller;

import com.finsight.backend.dto.transaction.TransactionCreateRequest;
import com.finsight.backend.dto.transaction.TransactionResponse;
import com.finsight.backend.dto.transaction.TransactionUpdateRequest;
import com.finsight.backend.service.TransactionService;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * CRUD endpoints for individual transactions of the logged-in user (base path /api/transactions).
 */
@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;


    /**
     * Adds one transaction manually.
     */
    // ============================================================
    // CREATE TRANSACTION
    // POST /api/transactions
    // ============================================================
    @PostMapping
    public ResponseEntity<TransactionResponse> createTransaction(
            @Valid @RequestBody TransactionCreateRequest request) {

        TransactionResponse response =
                transactionService.createTransaction(request);

        return ResponseEntity.ok(response);
    }


    /**
     * Lists all of the user's transactions.
     */
    // ============================================================
    // GET ALL TRANSACTIONS
    // GET /api/transactions
    // ============================================================
    @GetMapping
    public ResponseEntity<List<TransactionResponse>> getMyTransactions() {

        List<TransactionResponse> transactions =
                transactionService.getMyTransactions();

        return ResponseEntity.ok(transactions);
    }


    /**
     * Returns one transaction.
     */
    // ============================================================
    // GET ONE TRANSACTION
    // GET /api/transactions/{id}
    // ============================================================
    @GetMapping("/{id}")
    public ResponseEntity<TransactionResponse> getTransactionById(
            @PathVariable Long id) {

        TransactionResponse response =
                transactionService.getTransactionById(id);

        return ResponseEntity.ok(response);
    }


    /**
     * Edits one transaction.
     */
    // ============================================================
    // UPDATE TRANSACTION
    // PUT /api/transactions/{id}
    // ============================================================
    @PutMapping("/{id}")
    public ResponseEntity<TransactionResponse> updateTransaction(
            @PathVariable Long id,
            @Valid @RequestBody TransactionUpdateRequest request) {

        TransactionResponse response =
                transactionService.updateTransaction(
                        id,
                        request
                );

        return ResponseEntity.ok(response);
    }


    // ============================================================
    // DELETE TRANSACTION
    // DELETE /api/transactions/{id}
    // ============================================================
    @DeleteMapping("/{id}")
        public ResponseEntity<Void> deleteTransaction(
                @PathVariable Long id) {

        transactionService.deleteTransaction(id);

        return ResponseEntity.noContent().build();
   }
}