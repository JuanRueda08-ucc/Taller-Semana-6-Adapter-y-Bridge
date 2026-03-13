package com.hotel.model;

/**
 * Represents a hotel reservation.
 * Contains all the business logic for cost calculation including:
 * subtotal, tax, long-stay discount, and premium room surcharge.
 *
 * Demonstrates encapsulation and real programming logic inside methods.
 */
public class Reservation {

    // ── Constants ───────────────────────────────────────────────────────
    private static final double TAX_RATE              = 0.12;   // 12 %
    private static final double LONG_STAY_DISCOUNT    = 0.10;   // 10 %
    private static final int    LONG_STAY_THRESHOLD   = 5;      // nights

    // ── Fields ──────────────────────────────────────────────────────────
    private final String   guestName;
    private final RoomType roomType;
    private final int      numberOfNights;
    private final int      numberOfGuests;

    // Calculated values (computed once via calculateTotal)
    private double subtotal;
    private double tax;
    private double discount;
    private double surcharge;
    private double total;
    private boolean calculated;

    // ── Constructor ─────────────────────────────────────────────────────

    /**
     * Creates a new Reservation after validating all inputs.
     *
     * @throws IllegalArgumentException if any input is invalid.
     */
    public Reservation(String guestName, RoomType roomType,
                       int numberOfNights, int numberOfGuests) {

        // --- Input validation ---
        if (guestName == null || guestName.isBlank()) {
            throw new IllegalArgumentException("Guest name cannot be empty.");
        }
        if (roomType == null) {
            throw new IllegalArgumentException("Room type must be selected.");
        }
        if (numberOfNights < 1) {
            throw new IllegalArgumentException(
                    "Number of nights must be at least 1.");
        }
        if (!roomType.canAccommodate(numberOfGuests)) {
            throw new IllegalArgumentException(
                    roomType.getDisplayName() + " supports a maximum of "
                    + roomType.getMaxGuests() + " guests. You entered "
                    + numberOfGuests + ".");
        }

        this.guestName      = guestName.trim();
        this.roomType       = roomType;
        this.numberOfNights = numberOfNights;
        this.numberOfGuests = numberOfGuests;
        this.calculated     = false;
    }

    // ── Cost Calculation ────────────────────────────────────────────────

    /**
     * Performs the full cost calculation and stores results.
     * Can be called multiple times but recalculates each time
     * in case business rules are ever changed at runtime.
     *
     * @return The total reservation cost.
     */
    public double calculateTotal() {
        // Step 1: Subtotal = price per night × number of nights
        subtotal = roomType.getPricePerNight() * numberOfNights;

        // Step 2: Premium room surcharge (Deluxe 10 %, Suite 15 %)
        surcharge = roomType.calculateSurcharge(subtotal);

        // Step 3: Long-stay discount — applies to subtotal before surcharge
        if (numberOfNights > LONG_STAY_THRESHOLD) {
            discount = subtotal * LONG_STAY_DISCOUNT;
        } else {
            discount = 0.0;
        }

        // Step 4: Tax on (subtotal + surcharge − discount)
        double taxableAmount = subtotal + surcharge - discount;
        tax = taxableAmount * TAX_RATE;

        // Step 5: Total
        total = taxableAmount + tax;

        calculated = true;
        return total;
    }

    // ── Getters ─────────────────────────────────────────────────────────

    public String   getGuestName()      { return guestName; }
    public RoomType getRoomType()       { return roomType; }
    public int      getNumberOfNights() { return numberOfNights; }
    public int      getNumberOfGuests() { return numberOfGuests; }
    public double   getSubtotal()       { return subtotal; }
    public double   getTax()            { return tax; }
    public double   getDiscount()       { return discount; }
    public double   getSurcharge()      { return surcharge; }
    public double   getTotal()          { return total; }
    public boolean  isCalculated()      { return calculated; }

    // ── Summary ─────────────────────────────────────────────────────────

    /**
     * Builds a human-readable summary of the reservation and its costs.
     * Useful for displaying in the UI result panel.
     */
    public String getSummary() {
        if (!calculated) {
            calculateTotal();
        }

        StringBuilder sb = new StringBuilder();
        sb.append("===== Reservation Summary =====\n");
        sb.append("Guest       : ").append(guestName).append("\n");
        sb.append("Room        : ").append(roomType.getDisplayName()).append("\n");
        sb.append("Nights      : ").append(numberOfNights).append("\n");
        sb.append("Guests      : ").append(numberOfGuests).append("\n");
        sb.append("-------------------------------\n");
        sb.append(String.format("Subtotal    : COP %,.0f%n", subtotal));
        sb.append(String.format("Surcharge   : COP %,.0f%n", surcharge));
        sb.append(String.format("Discount    : -COP %,.0f%n", discount));
        sb.append(String.format("Tax (12%%)   : COP %,.0f%n", tax));
        sb.append("-------------------------------\n");
        sb.append(String.format("TOTAL       : COP %,.0f%n", total));
        return sb.toString();
    }
}
