package com.hotel.factory;

import com.hotel.bridge.AppSender;
import com.hotel.bridge.EmailSender;
import com.hotel.bridge.NotificationSender;
import com.hotel.bridge.SmsSender;

/**
 * FACTORY METHOD PATTERN — Notification sender factory.
 *
 * Creates the appropriate {@link NotificationSender} implementor
 * based on a string identifier.  This keeps channel-selection
 * logic outside the UI.
 */
public class NotificationSenderFactory {

    /**
     * Creates a NotificationSender for the given channel name.
     *
     * @param channelName One of "Email", "SMS", or "App".
     * @return A {@link NotificationSender} instance.
     * @throws IllegalArgumentException if the channel name is unknown.
     */
    public static NotificationSender create(String channelName) {
        if (channelName == null || channelName.isBlank()) {
            throw new IllegalArgumentException(
                    "Notification channel name cannot be empty.");
        }

        return switch (channelName.trim()) {
            case "Email" -> new EmailSender();
            case "SMS"   -> new SmsSender();
            case "App"   -> new AppSender();
            default -> throw new IllegalArgumentException(
                    "Unknown notification channel: " + channelName
                    + ". Supported channels: Email, SMS, App.");
        };
    }

    /**
     * Returns the list of supported channel names.
     */
    public static String[] getAvailableChannels() {
        return new String[]{ "Email", "SMS", "App" };
    }
}
