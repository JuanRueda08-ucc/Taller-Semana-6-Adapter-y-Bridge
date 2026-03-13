package com.hotel.bridge;

import com.hotel.model.NotificationResult;

/**
 * BRIDGE PATTERN — Abstraction.
 *
 * Represents an abstract notification that holds a reference to a
 * {@link NotificationSender} (the implementor).  Subclasses define
 * different notification <b>types</b> (Basic, Urgent, Promotional),
 * while the sender defines the <b>channel</b> (Email, SMS, App).
 *
 * This separation is the essence of the Bridge pattern: the two
 * hierarchies can vary independently.
 */
public abstract class Notification {

    /** The implementor — the delivery channel used to send the notification. */
    protected final NotificationSender sender;

    /**
     * @param sender The notification channel to use for delivery.
     * @throws IllegalArgumentException if sender is {@code null}.
     */
    protected Notification(NotificationSender sender) {
        if (sender == null) {
            throw new IllegalArgumentException("NotificationSender cannot be null.");
        }
        this.sender = sender;
    }

    /**
     * Sends a notification to the given recipient.
     * Subclasses format the message according to their type
     * and then delegate delivery to the sender (implementor).
     *
     * @param recipient The target (email, phone, user ID).
     * @param subject   Short subject / title.
     * @param body      The message body.
     * @return A {@link NotificationResult} from the sender.
     */
    public abstract NotificationResult sendNotification(
            String recipient, String subject, String body);

    /**
     * Returns the display name of this notification type.
     */
    public abstract String getTypeName();

    // ── Shared utility ─────────────────────────────────────────────────

    /**
     * Validates common inputs shared by all notification types.
     *
     * @return An error message, or {@code null} if valid.
     */
    protected String validateInputs(String recipient, String subject, String body) {
        if (recipient == null || recipient.isBlank()) {
            return "Recipient cannot be empty.";
        }
        if (subject == null || subject.isBlank()) {
            return "Subject cannot be empty.";
        }
        if (body == null || body.isBlank()) {
            return "Notification body cannot be empty.";
        }
        return null; // inputs are valid
    }

    /**
     * Formats the subject and body into a single message string.
     */
    protected String formatMessage(String subject, String body) {
        return "Subject: " + subject + "\n\n" + body;
    }
}
