package com.finsight.backend.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.finsight.backend.dto.alert.AlertResponse;
import com.finsight.backend.service.AlertService;

import lombok.RequiredArgsConstructor;

/**
 * REST endpoints for financial alerts (base path /api/alerts). Alerts are tied to one upload
 * (uploadHistoryId) and belong to the logged-in user.
 */
@RestController
@RequestMapping("/api/alerts")
@RequiredArgsConstructor
public class AlertController {

    private final AlertService alertService;

    /**
     * Generates alerts for an upload by calling the AI alert agent, saves them and returns the
     * result.
     */
    @PostMapping("/generate/{uploadHistoryId}")
    public ResponseEntity<AlertResponse> generateAlerts(
            @PathVariable Long uploadHistoryId) {

        return ResponseEntity.ok(
                alertService.generateAlerts(uploadHistoryId)
        );
    }

    /**
     * Returns the saved alerts for an upload, newest first.
     */
    @GetMapping("/{uploadHistoryId}")
    public ResponseEntity<AlertResponse> getAlerts(
            @PathVariable Long uploadHistoryId) {

        return ResponseEntity.ok(
                alertService.getAlerts(uploadHistoryId)
        );
    }

    /**
     * Marks a single alert as read.
     */
    @PatchMapping("/{uploadHistoryId}/{alertId}/read")
    public ResponseEntity<AlertResponse> markAsRead(
            @PathVariable Long uploadHistoryId,
            @PathVariable Long alertId) {

        return ResponseEntity.ok(
                alertService.markAsRead(uploadHistoryId, alertId)
        );
    }

    /**
     * Marks every alert of an upload as read.
     */
    @PostMapping("/{uploadHistoryId}/read-all")
    public ResponseEntity<AlertResponse> markAllAsRead(
            @PathVariable Long uploadHistoryId) {

        return ResponseEntity.ok(
                alertService.markAllAsRead(uploadHistoryId)
        );
    }
}
