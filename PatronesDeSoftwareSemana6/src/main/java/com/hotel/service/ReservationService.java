package com.hotel.service;

import com.hotel.adapter.PaymentProcessor;
import com.hotel.bridge.Notification;
import com.hotel.bridge.NotificationSender;
import com.hotel.factory.NotificationFactory;
import com.hotel.factory.NotificationSenderFactory;
import com.hotel.factory.PaymentProcessorFactory;
import com.hotel.model.NotificationResult;
import com.hotel.model.PaymentResult;
import com.hotel.model.Reservation;
import com.hotel.model.RoomType;

/**
 * Service layer that orchestrates reservation operations.
 *
 * Coordinates:
 * - Reservation creation and cost calculation
 * - Payment processing (via Adapter pattern)
 * - Notification sending  (via Bridge pattern)
 *
 * This class contains no UI logic.  It uses the Factory Method
 * pattern to create processors and notifications.
 */
public class ReservationService {

    // ── Current reservation state ──────────────────────────────────────
    private Reservation currentReservation;

    // ── Reservation ────────────────────────────────────────────────────

    /**
     * Creates and validates a new reservation.
     *
     * @return The {@link Reservation} object (with costs already calculated).
     * @throws IllegalArgumentException if any input is invalid.
     */
    public Reservation createReservation(String guestName, RoomType roomType,
                                          int nights, int guests) {
        // The Reservation constructor performs all input validation
        currentReservation = new Reservation(guestName, roomType, nights, guests);
        currentReservation.calculateTotal();
        return currentReservation;
    }

    /**
     * Returns the currently active reservation, or {@code null}
     * if none has been created yet.
     */
    public Reservation getCurrentReservation() {
        return currentReservation;
    }

    // ── Payment (Adapter Pattern) ──────────────────────────────────────

    /**
     * Processes a payment for the current reservation using the
     * specified provider.  Uses the Factory Method pattern to
     * obtain the correct adapter.
     *
     * @param providerName One of "PayPal", "Stripe", or "Credit Card".
     * @return A normalized {@link PaymentResult}.
     * @throws IllegalStateException if no reservation exists.
     */
    public PaymentResult processPayment(String providerName) {
        if (currentReservation == null || !currentReservation.isCalculated()) {
            throw new IllegalStateException(
                    "A reservation must be created and calculated before processing payment.");
        }

        // Factory Method: create the adapter
        PaymentProcessor processor = PaymentProcessorFactory.create(providerName);

        // Prepare description
        String description = String.format(
                "Hotel reservation for %s — %s, %d night(s)",
                currentReservation.getGuestName(),
                currentReservation.getRoomType().getDisplayName(),
                currentReservation.getNumberOfNights());

        // Adapter Pattern: process payment through the normalized interface
        return processor.processPayment(currentReservation.getTotal(), description);
    }

    // ── Notification (Bridge Pattern) ──────────────────────────────────

    /**
     * Sends a reservation-confirmation notification using the
     * specified notification type and delivery channel.
     *
     * @param typeName    One of "Basic", "Urgent", or "Promotional".
     * @param channelName One of "Email", "SMS", or "App".
     * @param recipient   The target (email, phone, or user ID).
     * @return A {@link NotificationResult}.
     * @throws IllegalStateException if no reservation exists.
     */
    public NotificationResult sendConfirmation(String typeName,
                                                String channelName,
                                                String recipient) {
        if (currentReservation == null || !currentReservation.isCalculated()) {
            throw new IllegalStateException(
                    "A reservation must be created and calculated before sending a confirmation.");
        }

        // Factory Method: create the sender (implementor) and the notification (abstraction)
        NotificationSender sender       = NotificationSenderFactory.create(channelName);
        Notification       notification  = NotificationFactory.create(typeName, sender);

        // Build subject and body from the reservation data
        String subject = "Reservation Confirmation";
        String body    = currentReservation.getSummary();

        // Bridge Pattern: send through the composed notification + sender
        return notification.sendNotification(recipient, subject, body);
    }
}
