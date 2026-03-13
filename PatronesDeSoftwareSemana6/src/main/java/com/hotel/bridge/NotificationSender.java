package com.hotel.bridge;

import com.hotel.model.NotificationResult;

/**
 * BRIDGE PATTERN — Implementor interface.
 *
 * Defines the contract for notification delivery channels.
 * Each concrete implementor (Email, SMS, App) knows how to
 * deliver a message through its specific channel.
 *
 * The Notification abstraction hierarchy delegates to this
 * interface, allowing notification type and delivery channel
 * to vary independently.
 */
public interface NotificationSender {

    /**
     * Sends a message through this channel.
     *
     * @param recipient The target recipient (email, phone, user ID).
     * @param message   The fully formatted message to deliver.
     * @return A {@link NotificationResult} with delivery status.
     */
    NotificationResult send(String recipient, String message);

    /**
     * Returns the name of this delivery channel.
     */
    String getChannelName();
}
