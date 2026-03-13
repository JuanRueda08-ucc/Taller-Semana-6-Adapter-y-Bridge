package com.hotel.bridge;

import com.hotel.model.NotificationResult;

/**
 * BRIDGE PATTERN — Concrete Implementor.
 *
 * Delivers notifications via e-mail.
 * Validates the recipient format, wraps the message in a simple
 * HTML structure, and returns a {@link NotificationResult}.
 */
public class EmailSender implements NotificationSender {

    private static final String CHANNEL_NAME = "Email";

    @Override
    public NotificationResult send(String recipient, String message) {
        // ── Validate recipient ─────────────────────────────────────────
        if (recipient == null || recipient.isBlank()) {
            return NotificationResult.failure(CHANNEL_NAME,
                    "Recipient email address cannot be empty.");
        }
        if (!recipient.contains("@") || !recipient.contains(".")) {
            return NotificationResult.failure(CHANNEL_NAME,
                    "Invalid email format: " + recipient);
        }

        // ── Validate message ───────────────────────────────────────────
        if (message == null || message.isBlank()) {
            return NotificationResult.failure(CHANNEL_NAME,
                    "Email body cannot be empty.");
        }

        // ── Format as HTML email ───────────────────────────────────────
        String htmlMessage = formatAsHtml(message);

        // ── Simulate sending ───────────────────────────────────────────
        return new NotificationResult(
                true,
                CHANNEL_NAME,
                htmlMessage.length(),
                "Email sent successfully to " + recipient + "."
        );
    }

    @Override
    public String getChannelName() {
        return CHANNEL_NAME;
    }

    // ── Private helpers ────────────────────────────────────────────────

    /**
     * Wraps the plain-text message in a minimal HTML template.
     */
    private String formatAsHtml(String plainText) {
        StringBuilder html = new StringBuilder();
        html.append("<html><body style='font-family:Arial,sans-serif;'>");
        html.append("<h2>Hotel Reservation System</h2>");
        html.append("<hr/>");
        html.append("<p>").append(plainText.replace("\n", "<br/>")).append("</p>");
        html.append("<hr/>");
        html.append("<small>This is an automated message. Do not reply.</small>");
        html.append("</body></html>");
        return html.toString();
    }
}
