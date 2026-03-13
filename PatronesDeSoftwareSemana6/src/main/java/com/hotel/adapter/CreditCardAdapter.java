package com.hotel.adapter;

import com.hotel.model.PaymentResult;

/**
 * ADAPTER PATTERN — Adapter.
 *
 * Adapts the {@link CreditCardService} (which works in <b>centavos</b>
 * and uses numeric currency codes) to the common
 * {@link PaymentProcessor} interface (COP doubles).
 *
 * Responsibilities:
 * - Convert pesos to centavos
 * - Validate the payment amount
 * - Calculate provider commission (1.8 %)
 * - Enforce the COP 30,000,000 transaction limit
 * - Normalize the response into a {@link PaymentResult}
 */
public class CreditCardAdapter implements PaymentProcessor {

    private static final int COP_CURRENCY_CODE = 170;

    private final CreditCardService creditCardService;

    public CreditCardAdapter() {
        this.creditCardService = new CreditCardService();
    }

    @Override
    public PaymentResult processPayment(double amount, String description) {
        // ── Validate amount ────────────────────────────────────────────
        if (amount <= 0) {
            return PaymentResult.failure(
                    "Credit Card: Payment amount must be greater than zero.");
        }
        if (amount > creditCardService.getTransactionLimit()) {
            return PaymentResult.failure(
                    String.format("Credit Card: Amount COP %,.0f exceeds the COP %,.0f limit.",
                            amount, creditCardService.getTransactionLimit()));
        }

        // ── Convert pesos → centavos ──────────────────────────────────
        long amountInCentavos = Math.round(amount * 100);

        // ── Delegate to credit-card terminal API ───────────────────────
        String authCode = creditCardService.authorize(amountInCentavos, COP_CURRENCY_CODE);

        // ── Normalize response ─────────────────────────────────────────
        if (authCode == null) {
            return PaymentResult.failure(
                    "Credit Card: Authorization denied by the card issuer.");
        }

        // ── Calculate commission ───────────────────────────────────────
        double commission = amount * creditCardService.getCommissionRate();
        double totalCharged = amount + commission;

        return new PaymentResult(
                true,
                authCode,
                totalCharged,
                commission,
                String.format("Credit Card payment approved. Commission: COP %,.0f (1.8%%).",
                        commission)
        );
    }

    @Override
    public String getProviderName() {
        return "Credit Card";
    }
}
