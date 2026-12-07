package com.finsight.backend.dto.anomaly;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Response of unusual-spending detection: the period analysed, expense statistics (average and
 * standard deviation), the number of unusual transactions, the transactions themselves and a
 * summary.
 */
@Getter
@Setter
@NoArgsConstructor
public class AnomalyDetectionResponse {

    private Long analysisId;

    private Long uploadHistoryId;

    private String fileName;

    private LocalDate analysedFrom;

    private LocalDate analysedTo;

    private int totalTransactions;

    private int expenseTransactions;

    private BigDecimal averageExpense;

    private BigDecimal standardDeviation;

    private int anomalyCount;

    private List<AnomalyTransactionResponse> anomalies;

    private String summary;
}