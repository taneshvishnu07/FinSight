package com.finsight.backend.dto.alert;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * One alert shown in the alerts list: type, severity, title, message and whether it has been read.
 */
@Getter
@Setter
@NoArgsConstructor
public class AlertItemResponse {

    private Long id;

    private String type;

    private String severity;

    private String title;

    private String message;

    private String generatedBy;

    private Boolean isRead;

    private LocalDateTime createdAt;
}