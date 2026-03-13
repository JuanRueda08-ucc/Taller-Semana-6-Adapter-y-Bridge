package com.hotel.bridge;

import com.hotel.model.NotificationResult;

/**
 * BRIDGE PATTERN — Concrete Implementor.
 *
 * Delivers notifications via SMS.
 * Validates the phone number format, enforces the 160-character
 * SMS limit (truncating if necessary), and returns a
 * {@link NotificationResult}.
 */
public class SmsSender implements NotificationSender {

    private static final String CHANNEL_NAME     = "SMS";
    private static final int    MAX_SMS_LENGTH   = 160;

    @Override
    public NotificationResult send(String recipient, String message) {
        // ── Validate recipient ─────────────────────────────────────────
        if (recipient == null || recipient.isBlank()) {
            return NotificationResult.failure(CHANNEL_NAME,
                    "Phone number cannot be empty.");
        }
        // Simple phone validation: must be digits, optional leading +, 7-15 chars
        String cleaned = recipient.replaceAll("[\\s\\-()]", "");
        if (!cleaned.matches("\\+?\\d{7,15}")) {
            return NotificationResult.failure(CHANNEL_NAME,
                    "Invalid phone number format: " + recipient);
        }

        // ── Validate message ───────────────────────────────────────────
        if (message == null || message.isBlank()) {
            return NotificationResult.failure(CHANNEL_NAME,
                    "SMS body cannot be empty.");
        }

        // ── Enforce SMS length limit ───────────────────────────────────
        String smsBody = message;
        boolean truncated = false;
        if (smsBody.length() > MAX_SMS_LENGTH) {
            smsBody = smsBody.substring(0, MAX_SMS_LENGTH - 3) + "...";
            truncated = true;
        }

        // ── Simulate sending ───────────────────────────────────────────
        String details = "SMS sent to " + cleaned + ".";
        if (truncated) {
            details += " Message was truncated to " + MAX_SMS_LENGTH + " characters.";
        }

        return new NotificationResult(
                true,
                CHANNEL_NAME,
                smsBody.length(),
                details
        );
    }

    @Override
    public String getChannelName() {
        return CHANNEL_NAME;
    }
}
