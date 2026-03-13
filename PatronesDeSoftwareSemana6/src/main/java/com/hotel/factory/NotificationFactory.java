package com.hotel.factory;

import com.hotel.bridge.BasicNotification;
import com.hotel.bridge.Notification;
import com.hotel.bridge.NotificationSender;
import com.hotel.bridge.PromotionalNotification;
import com.hotel.bridge.UrgentNotification;

/**
 * FACTORY METHOD PATTERN — Notification factory.
 *
 * Creates the appropriate {@link Notification} abstraction
 * (Basic, Urgent, Promotional) and injects the given
 * {@link NotificationSender} into it (Bridge wiring).
 */
public class NotificationFactory {

    /**
     * Creates a Notification of the given type with the specified sender.
     *
     * @param typeName One of "Basic", "Urgent", or "Promotional".
     * @param sender   The channel to deliver through (Email, SMS, App).
     * @return A configured {@link Notification}.
     * @throws IllegalArgumentException if the type name is unknown.
     */
    public static Notification create(String typeName, NotificationSender sender) {
        if (typeName == null || typeName.isBlank()) {
            throw new IllegalArgumentException(
                    "Notification type name cannot be empty.");
        }
        if (sender == null) {
            throw new IllegalArgumentException(
                    "NotificationSender cannot be null.");
        }

        return switch (typeName.trim()) {
            case "Basic"       -> new BasicNotification(sender);
            case "Urgent"      -> new UrgentNotification(sender);
            case "Promotional" -> new PromotionalNotification(sender);
            default -> throw new IllegalArgumentException(
                    "Unknown notification type: " + typeName
                    + ". Supported types: Basic, Urgent, Promotional.");
        };
    }

    /**
     * Returns the list of supported notification type names.
     */
    public static String[] getAvailableTypes() {
        return new String[]{ "Basic", "Urgent", "Promotional" };
    }
}
