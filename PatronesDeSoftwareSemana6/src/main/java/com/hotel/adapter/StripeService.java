package com.hotel.adapter;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * ADAPTER PATTERN — Adaptee (external service with incompatible API).
 *
 * Simulates the Stripe Charges API.  Its method signature
 * ({@code chargeCard(Map&lt;String,Object&gt;)}) uses a parameter map,
 * which is intentionally different from the common
 * {@link PaymentProcessor} interface.
 *
 * Business rules:
 * - Transaction limit : COP 40,000,000
 * - Commission rate   : 2.9 %
 */
public class StripeService {

    private static final double TRANSACTION_LIMIT = 40_000_000.00;
    private static final double COMMISSION_RATE   = 0.029;

    /**
     * Charges a card using Stripe's parameter-map approach.
     *
     * Expected keys in {@code params}:
     * <ul>
     *   <li>{@code "amount"}      — Double, amount in COP</li>
     *   <li>{@code "currency"}    — String, e.g. "COP"</li>
     *   <li>{@code "description"} — String, charge description</li>
     * </ul>
     *
     * @param params A map of charge parameters.
     * @return A map with keys {@code "id"} and {@code "status"},
     *         or an error map with key {@code "error"}.
     */
    public Map<String, String> chargeCard(Map<String, Object> params) {
        Map<String, String> response = new HashMap<>();

        // Validate required parameters
        if (params == null || !params.containsKey("amount")) {
            response.put("error", "Missing required parameter: amount");
            return response;
        }

        double amount;
        try {
            amount = ((Number) params.get("amount")).doubleValue();
        } catch (ClassCastException e) {
            response.put("error", "Invalid amount format");
            return response;
        }

        // Enforce transaction limit
        if (amount <= 0 || amount > TRANSACTION_LIMIT) {
            response.put("error",
                    String.format("Amount COP %,.0f is outside the allowed range (0 – COP %,.0f).",
                            amount, TRANSACTION_LIMIT));
            return response;
        }

        // Simulate successful charge
        response.put("id", "STRIPE-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        response.put("status", "succeeded");
        return response;
    }

    public double getTransactionLimit() { return TRANSACTION_LIMIT; }
    public double getCommissionRate()   { return COMMISSION_RATE; }
}
