package com.hotel.model;

/**
 * Normalized result object returned by every PaymentProcessor adapter.
 * This ensures a uniform response regardless of which external
 * payment provider was used (Adapter Pattern).
 */
public class PaymentResult {

    private final boolean success;
    private final String  transactionId;
    private final double  amountCharged;
    private final double  commission;
    private final String  message;

    /**
     * @param success       Whether the payment was approved.
     * @param transactionId Unique identifier for the transaction.
     * @param amountCharged Final amount debited (including commission).
     * @param commission    Provider commission deducted.
     * @param message       Human-readable status message.
     */
    public PaymentResult(boolean success, String transactionId,
                         double amountCharged, double commission,
                         String message) {
        this.success       = success;
        this.transactionId = transactionId;
        this.amountCharged = amountCharged;
        this.commission    = commission;
        this.message       = message;
    }

    // ── Convenience factory for failures ────────────────────────────────

    /**
     * Creates a failed PaymentResult with zero amounts.
     */
    public static PaymentResult failure(String reason) {
        return new PaymentResult(false, "N/A", 0.0, 0.0, reason);
    }

    // ── Getters ─────────────────────────────────────────────────────────

    public boolean isSuccess()        { return success; }
    public String  getTransactionId() { return transactionId; }
    public double  getAmountCharged() { return amountCharged; }
    public double  getCommission()    { return commission; }
    public String  getMessage()       { return message; }

    // ── Display ─────────────────────────────────────────────────────────

    /**
     * Returns a formatted summary suitable for displaying in the UI.
     */
    public String getSummary() {
        StringBuilder sb = new StringBuilder();
        sb.append("===== Payment Result =====\n");
        sb.append("Status        : ").append(success ? "APPROVED" : "REJECTED").append("\n");
        sb.append("Transaction ID: ").append(transactionId).append("\n");
        sb.append(String.format("Amount Charged: COP %,.0f%n", amountCharged));
        sb.append(String.format("Commission    : COP %,.0f%n", commission));
        sb.append("Message       : ").append(message).append("\n");
        return sb.toString();
    }
}
