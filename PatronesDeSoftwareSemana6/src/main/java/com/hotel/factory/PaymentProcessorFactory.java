package com.hotel.factory;

import com.hotel.adapter.CreditCardAdapter;
import com.hotel.adapter.PayPalAdapter;
import com.hotel.adapter.PaymentProcessor;
import com.hotel.adapter.StripeAdapter;

/**
 * FACTORY METHOD PATTERN — Payment processor factory.
 *
 * Creates the appropriate {@link PaymentProcessor} adapter
 * based on a string identifier.  This centralizes object creation,
 * validates input, and keeps the UI free of conditional logic.
 */
public class PaymentProcessorFactory {

    /**
     * Creates a PaymentProcessor for the given provider name.
     *
     * @param providerName One of "PayPal", "Stripe", or "Credit Card".
     * @return A fully configured {@link PaymentProcessor}.
     * @throws IllegalArgumentException if the provider name is unknown.
     */
    public static PaymentProcessor create(String providerName) {
        if (providerName == null || providerName.isBlank()) {
            throw new IllegalArgumentException(
                    "Payment provider name cannot be empty.");
        }

        return switch (providerName.trim()) {
            case "PayPal"      -> new PayPalAdapter();
            case "Stripe"      -> new StripeAdapter();
            case "Credit Card" -> new CreditCardAdapter();
            default -> throw new IllegalArgumentException(
                    "Unknown payment provider: " + providerName
                    + ". Supported providers: PayPal, Stripe, Credit Card.");
        };
    }

    /**
     * Returns the list of supported provider names (useful for populating
     * the UI combo box).
     */
    public static String[] getAvailableProviders() {
        return new String[]{ "PayPal", "Stripe", "Credit Card" };
    }
}
