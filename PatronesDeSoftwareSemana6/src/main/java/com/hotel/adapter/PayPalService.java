package com.hotel.adapter;

import java.util.UUID;

/**
 * ADAPTER PATTERN — Adaptee (external service with incompatible API).
 *
 * Simulates the PayPal REST API.  Its method signature
 * ({@code sendPayment(String, double)}) is intentionally different
 * from the common {@link PaymentProcessor} interface to justify
 * the need for an adapter.
 *
 * Business rules:
 * - Transaction limit : COP 20,000,000
 * - Commission rate   : 3.5 %
 */
public class PayPalService {

    private static final double TRANSACTION_LIMIT = 20_000_000.00;
    private static final double COMMISSION_RATE   = 0.035;

    /**
     * Sends a payment through the PayPal API.
     *
     * @param recipientEmail The merchant e-mail address.
     * @param value          The payment value in COP.
     * @return A confirmation code, or {@code null} if the payment fails.
     */
    public String sendPayment(String recipientEmail, double value) {
        // Validate recipient
        if (recipientEmail == null || !recipientEmail.contains("@")) {
            return null; // PayPal rejects invalid e-mails
        }
        // Enforce transaction limit
        if (value <= 0 || value > TRANSACTION_LIMIT) {
            return null;
        }
        // Simulate successful processing
        return "PP-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    public double getTransactionLimit() { return TRANSACTION_LIMIT; }
    public double getCommissionRate()   { return COMMISSION_RATE; }
}
