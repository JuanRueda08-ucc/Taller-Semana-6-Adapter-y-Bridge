package com.hotel.bridge;

import com.hotel.model.NotificationResult;

/**
 * BRIDGE PATTERN — Refined Abstraction.
 *
 * A standard notification with no special formatting.
 * Validates inputs, formats the message, and delegates
 * delivery to the channel (implementor).
 */
public class BasicNotification extends Notification {

    public BasicNotification(NotificationSender sender) {
        super(sender);
    }

    @Override
    public NotificationResult sendNotification(
            String recipient, String subject, String body) {

        // ── Input validation ───────────────────────────────────────────
        String error = validateInputs(recipient, subject, body);
        if (error != null) {
            return NotificationResult.failure(sender.getChannelName(), error);
        }

        // ── Format message (standard) ──────────────────────────────────
        String formattedMessage = formatMessage(subject, body);

        // ── Delegate to sender ─────────────────────────────────────────
        return sender.send(recipient, formattedMessage);
    }

    @Override
    public String getTypeName() {
        return "Basic";
    }
}
