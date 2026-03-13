package com.hotel.bridge;

import com.hotel.model.NotificationResult;

/**
 * BRIDGE PATTERN — Refined Abstraction.
 *
 * A promotional notification that wraps the message in a
 * marketing-style banner with a discount mention.
 * This optional subclass shows that the abstraction hierarchy
 * can be extended without modifying the sender hierarchy.
 */
public class PromotionalNotification extends Notification {

    private static final String PROMO_BANNER =
            "========================================\n"
          + "    SPECIAL OFFER — HOTEL RESERVATION    \n"
          + "========================================\n\n";

    private static final String PROMO_FOOTER =
            "\n\n----------------------------------------\n"
          + "Use code HOTEL2026 for 15% off your next stay!\n"
          + "Terms and conditions apply.\n";

    public PromotionalNotification(NotificationSender sender) {
        super(sender);
    }

    @Override
    public NotificationResult sendNotification(
            String recipient, String subject, String body) {

        // ── Input validation ───────────────────────────────────────────
        String error = validateInputs(recipient, subject, body);
        if (error != null) {
            return NotificationResult.failure(sender.getChannelName(), error);
        }

        // ── Promotional formatting ─────────────────────────────────────
        String promoSubject = "🎉 " + subject + " — Exclusive Offer!";
        String promoBody = PROMO_BANNER + body + PROMO_FOOTER;

        // ── Format and delegate ────────────────────────────────────────
        String formattedMessage = formatMessage(promoSubject, promoBody);
        return sender.send(recipient, formattedMessage);
    }

    @Override
    public String getTypeName() {
        return "Promotional";
    }
}
