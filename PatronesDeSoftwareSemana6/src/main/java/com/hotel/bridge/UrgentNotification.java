package com.hotel.bridge;

import com.hotel.model.NotificationResult;

/**
 * BRIDGE PATTERN — Refined Abstraction.
 *
 * An urgent notification that adds an [URGENT] prefix,
 * uppercases the subject, and appends an urgency notice
 * before delegating delivery to the channel (implementor).
 */
public class UrgentNotification extends Notification {

    private static final String URGENCY_PREFIX = "[URGENT] ";

    public UrgentNotification(NotificationSender sender) {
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

        // ── Urgent formatting ──────────────────────────────────────────
        String urgentSubject = URGENCY_PREFIX + subject.toUpperCase();

        String urgentBody = "*** IMMEDIATE ATTENTION REQUIRED ***\n\n"
                + body + "\n\n"
                + "This notification has been flagged as URGENT. "
                + "Please take action as soon as possible.";

        // ── Format and delegate ────────────────────────────────────────
        String formattedMessage = formatMessage(urgentSubject, urgentBody);
        return sender.send(recipient, formattedMessage);
    }

    @Override
    public String getTypeName() {
        return "Urgent";
    }
}
