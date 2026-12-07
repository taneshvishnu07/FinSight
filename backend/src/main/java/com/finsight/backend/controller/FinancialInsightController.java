package com.finsight.backend.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.finsight.backend.dto.insight.FinancialInsightResponse;
import com.finsight.backend.service.FinancialInsightService;

import lombok.RequiredArgsConstructor;

/**
 * Serves the financial health overview and priority insights used by the Dashboard and the
 * Financial Report pages.
 */
@RestController
@RequestMapping("/api/insights")
@RequiredArgsConstructor
public class FinancialInsightController {

    private final FinancialInsightService financialInsightService;


    /**
     * Builds the health score, summary, explanations and priority insights from the user's latest
     * analysis.
     */
    @GetMapping
    public ResponseEntity<FinancialInsightResponse> generateInsights() {

        FinancialInsightResponse response =
                financialInsightService.generateInsights();

        return ResponseEntity.ok(
                response
        );
    }
}