package com.finsight.backend.service;

import com.finsight.backend.dto.alert.AlertResponse;

/**
 * Service contract for alerts. The implementation calls the AI alert agent and stores the results.
 */
public interface AlertService {

    /**
     * Creates alerts for an upload.
     */
    AlertResponse generateAlerts(Long uploadHistoryId);

    /**
     * Returns the saved alerts of an upload.
     */
    AlertResponse getAlerts(Long uploadHistoryId);

    /**
     * Marks all alerts of an upload as read.
     */
    AlertResponse markAllAsRead(Long uploadHistoryId);

    /**
     * Marks one alert as read.
     */
    AlertResponse markAsRead(Long uploadHistoryId, Long alertId);
}
