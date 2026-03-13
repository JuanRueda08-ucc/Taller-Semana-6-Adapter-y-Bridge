package com.hotel.adapter;

import com.hotel.model.PaymentResult;

/**
 * ADAPTER PATTERN — Target Interface.
 *
 * Defines the common contract that the reservation system uses
 * to process payments. Every payment provider must be adapted
 * to this interface so the rest of the application is decoupled
 * from provider-specific APIs.
 */
public interface PaymentProcessor {

    /**
     * Processes a payment for the given amount.
     *
     * @param amount      The amount to charge in USD.
     * @param description A human-readable description of the charge.
     * @return A normalized {@link PaymentResult}.
     */
    PaymentResult processPayment(double amount, String description);

    /**
     * Returns the display name of this payment provider.
     */
    String getProviderName();
}
