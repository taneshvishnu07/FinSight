package com.finsight.backend.dto.response;

import java.math.BigDecimal;

import lombok.Getter;
import lombok.Setter;

/**
 * Summary figures for the dashboard (totals and counts).
 */
@Getter
@Setter
public class DashboardResponse {

    private BigDecimal totalIncome;

    private BigDecimal totalExpense;

    private BigDecimal totalSavings;

    private Integer recurringSubscriptions;

    private Integer unusualTransactions;

    private Integer recommendationCount;

}