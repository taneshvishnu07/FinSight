package com.finsight.backend.service;

import com.finsight.backend.dto.forecast.ForecastResponse;

/**
 * Service contract for expense forecasting.
 */
public interface ForecastService {

    /**
     * Forecasts expenses for the next monthsAhead months.
     */
    ForecastResponse forecast(Long uploadHistoryId, int monthsAhead);
}
