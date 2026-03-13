package com.hotel.adapter;

import java.util.UUID;

/**
 * ADAPTER PATTERN — Adaptee (external service with incompatible API).
 *
 * Simulates a traditional credit-card processing terminal.
 * Its API works in <b>centavos</b> and uses a numeric currency code,
 * which is intentionally different from the COP-based
 * {@link PaymentProcessor} interface.
 *
 * Business rules:
 * - Transaction limit : COP 30,000,000
 * - Commission rate   : 1.8 %
 */
public class CreditCardService {

    private static final double TRANSACTION_LIMIT = 30_000_000.00;
    private static final double COMMISSION_RATE   = 0.018;

    /**
     * Authorizes a credit-card transaction.
     *
     * @param amountInCents The charge amount expressed in centavos
     *                      (e.g. 10000 = COP 100).
     * @param currencyCode  ISO 4217 numeric code (170 = COP).
     * @return An authorization code, or {@code null} if rejected.
     */
    public String authorize(long amountInCents, int currencyCode) {
        // Only COP is accepted
        if (currencyCode != 170) {
            return null;
        }

        // Validate amount
        if (amountInCents <= 0) {
            return null;
        }

        // Convert centavos to pesos for limit check
        double amountInPesos = amountInCents / 100.0;
        if (amountInPesos > TRANSACTION_LIMIT) {
            return null;
        }

        // Simulate successful authorization
        return "CC-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    public double getTransactionLimit() { return TRANSACTION_LIMIT; }
    public double getCommissionRate()   { return COMMISSION_RATE; }
}
