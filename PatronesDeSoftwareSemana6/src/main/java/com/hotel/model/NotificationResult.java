package com.hotel.model;

/**
 * Result object returned after sending a notification through any channel.
 * This provides a uniform response for Email, SMS, and App notifications
 * (Bridge Pattern).
 */
public class NotificationResult {

    private final boolean sent;
    private final String  channel;
    private final int     messageLength;
    private final String  details;

    /**
     * @param sent          Whether the notification was successfully sent.
     * @param channel       The delivery channel used (Email / SMS / App).
     * @param messageLength Length of the final formatted message.
     * @param details       Human-readable status or error details.
     */
    public NotificationResult(boolean sent, String channel,
                              int messageLength, String details) {
        this.sent          = sent;
        this.channel       = channel;
        this.messageLength = messageLength;
        this.details       = details;
    }

    // ── Convenience factory for failures ────────────────────────────────

    public static NotificationResult failure(String channel, String reason) {
        return new NotificationResult(false, channel, 0, reason);
    }

    // ── Getters ─────────────────────────────────────────────────────────

    public boolean isSent()          { return sent; }
    public String  getChannel()      { return channel; }
    public int     getMessageLength(){ return messageLength; }
    public String  getDetails()      { return details; }

    // ── Display ─────────────────────────────────────────────────────────

    public String getSummary() {
        StringBuilder sb = new StringBuilder();
        sb.append("===== Notification Result =====\n");
        sb.append("Status         : ").append(sent ? "SENT" : "FAILED").append("\n");
        sb.append("Channel        : ").append(channel).append("\n");
        sb.append("Message Length : ").append(messageLength).append(" chars\n");
        sb.append("Details        : ").append(details).append("\n");
        return sb.toString();
    }
}
