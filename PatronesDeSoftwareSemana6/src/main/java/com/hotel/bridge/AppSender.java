package com.hotel.bridge;

import com.hotel.model.NotificationResult;

/**
 * BRIDGE PATTERN — Concrete Implementor.
 *
 * Delivers notifications via the hotel's mobile application
 * (push notification).  Validates the user-ID format,
 * wraps the message with push metadata, and returns a
 * {@link NotificationResult}.
 */
public class AppSender implements NotificationSender {

    private static final String CHANNEL_NAME = "App";

    @Override
    public NotificationResult send(String recipient, String message) {
        // ── Validate recipient (user ID) ───────────────────────────────
        if (recipient == null || recipient.isBlank()) {
            return NotificationResult.failure(CHANNEL_NAME,
                    "App user ID cannot be empty.");
        }
        // User-ID must be alphanumeric, at least 3 characters
        if (!recipient.matches("[A-Za-z0-9_]{3,30}")) {
            return NotificationResult.failure(CHANNEL_NAME,
                    "Invalid app user ID: " + recipient
                    + ". Must be 3–30 alphanumeric characters.");
        }

        // ── Validate message ───────────────────────────────────────────
        if (message == null || message.isBlank()) {
            return NotificationResult.failure(CHANNEL_NAME,
                    "Push notification body cannot be empty.");
        }

        // ── Wrap with push-notification metadata ───────────────────────
        String pushPayload = buildPushPayload(recipient, message);

        // ── Simulate sending ───────────────────────────────────────────
        return new NotificationResult(
                true,
                CHANNEL_NAME,
                pushPayload.length(),
                "Push notification delivered to user [" + recipient + "]."
        );
    }

    @Override
    public String getChannelName() {
        return CHANNEL_NAME;
    }

    // ── Private helpers ────────────────────────────────────────────────

    /**
     * Builds a JSON-like push payload (simulated).
     */
    private String buildPushPayload(String userId, String body) {
        return "{ \"to\": \"" + userId
             + "\", \"title\": \"Hotel Reservation\""
             + ", \"body\": \"" + body.replace("\"", "'")
             + "\", \"priority\": \"high\" }";
    }
}
