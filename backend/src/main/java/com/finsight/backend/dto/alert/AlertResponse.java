package com.finsight.backend.dto.alert;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Response for the alerts API: the upload id and the list of alerts.
 */
@Getter
@Setter
@NoArgsConstructor
public class AlertResponse {

    private Long analysisId;
    private Long uploadHistoryId;
    private int alertCount;
    private int unreadCount;
    private LocalDateTime generatedAt;
    private List<AlertItemResponse> alerts = new ArrayList<>();
    private String summary;

    @Getter
    @Setter
    @NoArgsConstructor
    public static class AlertItemResponse {

        private Long id;
        private String type;
        private String severity;
        private String title;
        private String message;
        private Boolean isRead;
        private String generatedBy;
    }
}
