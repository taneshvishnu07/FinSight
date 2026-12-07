package com.finsight.backend.exception;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * Turns exceptions into consistent JSON error responses so the frontend always receives a readable
 * message.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Bean validation failed (400). Returns the first field error message.
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidation(
            MethodArgumentNotValidException exception) {

        String message = exception.getBindingResult()
                .getFieldErrors()
                .stream()
                .findFirst()
                .map(error -> error.getDefaultMessage())
                .orElse("Please check the submitted information.");

        return build(HttpStatus.BAD_REQUEST, message);
    }

    /**
     * Invalid input (400).
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, Object>> handleIllegalArgument(
            IllegalArgumentException exception) {
        return build(HttpStatus.BAD_REQUEST, safeMessage(exception, "Invalid request."));
    }

    /**
     * Database rule broken, such as a duplicate email (409).
     */
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Map<String, Object>> handleDataIntegrity(
            DataIntegrityViolationException exception) {
        return build(HttpStatus.CONFLICT, "This operation conflicts with existing FinSight data. Please refresh and try again.");
    }

    /**
     * Business-rule or runtime error. Returns a user-safe message.
     */
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Map<String, Object>> handleRuntime(
            RuntimeException exception) {
        String message = userSafeRuntimeMessage(exception);
        if (message.equalsIgnoreCase("Financial profile not found.")) {
            return build(HttpStatus.NOT_FOUND, message);
        }
        return build(HttpStatus.BAD_REQUEST, message);
    }

    /**
     * Fallback for anything unexpected (500) without leaking internal details.
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleException(
            Exception exception) {
        return build(HttpStatus.INTERNAL_SERVER_ERROR, "An unexpected server error occurred. Please try again.");
    }

    /**
     * Creates the error response body with status and message.
     */
    private ResponseEntity<Map<String, Object>> build(
            HttpStatus status, String message) {

        Map<String, Object> body = new LinkedHashMap<>();
        body.put("status", status.value());
        body.put("error", status.getReasonPhrase());
        body.put("message", message);
        return ResponseEntity.status(status).body(body);
    }

    /**
     * Returns the exception message, or a fallback when it is empty.
     */
    private String safeMessage(Exception exception, String fallback) {
        String message = exception.getMessage();
        return message == null || message.isBlank() ? fallback : message;
    }

    /**
     * Decides whether a runtime message is safe to show to the user.
     */
    private String userSafeRuntimeMessage(RuntimeException exception) {
        String message = exception.getMessage();
        if (message == null || message.isBlank()) {
            return "The request could not be completed.";
        }
        String lower = message.toLowerCase();
        if (lower.contains("duplicate entry")
                || lower.contains("could not execute statement")
                || lower.contains("constraint [")
                || lower.contains("sql [")) {
            return "The operation could not be completed because it conflicts with existing data.";
        }
        return message;
    }
}
