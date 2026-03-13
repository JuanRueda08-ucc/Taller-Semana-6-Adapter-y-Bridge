package com.hotel.adapter;

import com.hotel.model.PaymentResult;

import java.util.HashMap;
import java.util.Map;

/**
 * ADAPTER PATTERN — Adapter.
 *
 * Adapts the {@link StripeService} (which uses a {@code Map}-based API)
 * to the common {@link PaymentProcessor} interface.
 *
 * Responsibilities:
 * - Validate the payment amount
 * - Build the parameter map expected by Stripe
 * - Calculate provider commission (2.9 %)
 * - Enforce Stripe's COP 40,000,000 transaction limit
 * - Normalize the response into a {@link PaymentResult}
 */
public class StripeAdapter implements PaymentProcessor {

    private final StripeService stripeService;

    public StripeAdapter() {
        this.stripeService = new StripeService();
    }

    @Override
    public PaymentResult processPayment(double amount, String description) {
        // ── Validate amount ────────────────────────────────────────────
        if (amount <= 0) {
            return PaymentResult.failure(
                    "Stripe: Payment amount must be greater than zero.");
        }
        if (amount > stripeService.getTransactionLimit()) {
            return PaymentResult.failure(
                    String.format("Stripe: Amount COP %,.0f exceeds the COP %,.0f transaction limit.",
                            amount, stripeService.getTransactionLimit()));
        }

        // ── Build parameter map (Stripe's expected format) ─────────────
        Map<String, Object> params = new HashMap<>();
        params.put("amount", amount);
        params.put("currency", "COP");
        params.put("description", description != null ? description : "Hotel reservation");

        // ── Delegate to Stripe's own API ───────────────────────────────
        Map<String, String> response = stripeService.chargeCard(params);

        // ── Check for errors ───────────────────────────────────────────
        if (response.containsKey("error")) {
            return PaymentResult.failure("Stripe: " + response.get("error"));
        }

        // ── Calculate commission ───────────────────────────────────────
        double commission = amount * stripeService.getCommissionRate();
        double totalCharged = amount + commission;

        // ── Normalize response ─────────────────────────────────────────
        return new PaymentResult(
                true,
                response.get("id"),
                totalCharged,
                commission,
                String.format("Stripe payment approved. Commission: COP %,.0f (2.9%%).",
                        commission)
        );
    }

    @Override
    public String getProviderName() {
        return "Stripe";
    }
}
