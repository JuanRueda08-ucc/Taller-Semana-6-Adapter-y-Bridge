package com.hotel.adapter;

import com.hotel.model.PaymentResult;

/**
 * ADAPTER PATTERN — Adapter.
 *
 * Adapts the {@link PayPalService} (which uses its own API with
 * {@code sendPayment(String, double)}) to the common
 * {@link PaymentProcessor} interface expected by the system.
 *
 * Responsibilities:
 * - Validate the payment amount
 * - Calculate provider commission
 * - Enforce PayPal's transaction limit
 * - Normalize the response into a {@link PaymentResult}
 */
public class PayPalAdapter implements PaymentProcessor {

    private static final String MERCHANT_EMAIL = "hotel-reservations@hotel.com";

    private final PayPalService payPalService;

    public PayPalAdapter() {
        this.payPalService = new PayPalService();
    }

    @Override
    public PaymentResult processPayment(double amount, String description) {
        // ── Validate amount ────────────────────────────────────────────
        if (amount <= 0) {
            return PaymentResult.failure(
                    "PayPal: Payment amount must be greater than zero.");
        }
        if (amount > payPalService.getTransactionLimit()) {
            return PaymentResult.failure(
                    String.format("PayPal: Amount COP %,.0f exceeds the COP %,.0f transaction limit.",
                            amount, payPalService.getTransactionLimit()));
        }

        // ── Calculate commission ───────────────────────────────────────
        double commission = amount * payPalService.getCommissionRate();
        double totalCharged = amount + commission;

        // ── Delegate to PayPal's own API ───────────────────────────────
        String confirmationCode = payPalService.sendPayment(MERCHANT_EMAIL, amount);

        // ── Normalize response ─────────────────────────────────────────
        if (confirmationCode == null) {
            return PaymentResult.failure(
                    "PayPal: Transaction was rejected by the provider.");
        }

        return new PaymentResult(
                true,
                confirmationCode,
                totalCharged,
                commission,
                String.format("PayPal payment approved. Commission: COP %,.0f (3.5%%).",
                        commission)
        );
    }

    @Override
    public String getProviderName() {
        return "PayPal";
    }
}
