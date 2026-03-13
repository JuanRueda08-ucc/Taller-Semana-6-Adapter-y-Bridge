package com.hotel.model;

/**
 * Enum representing the available room types in the hotel.
 * Each room type defines a base price per night, maximum guest capacity,
 * and a premium surcharge percentage applied for luxury rooms.
 */
public enum RoomType {

    STANDARD("Standard Room", 150_000.00, 2, 0.00),
    DELUXE("Deluxe Room",     350_000.00, 4, 0.10),
    SUITE("Suite Room",       700_000.00, 6, 0.15);

    private final String displayName;
    private final double pricePerNight;
    private final int    maxGuests;
    private final double surchargeRate;

    /**
     * @param displayName   Human-readable label shown in the UI.
     * @param pricePerNight Base cost per night in COP.
     * @param maxGuests     Maximum number of guests allowed.
     * @param surchargeRate Premium surcharge as a fraction (0.10 = 10 %).
     */
    RoomType(String displayName, double pricePerNight, int maxGuests, double surchargeRate) {
        this.displayName   = displayName;
        this.pricePerNight = pricePerNight;
        this.maxGuests     = maxGuests;
        this.surchargeRate = surchargeRate;
    }

    // ── Getters ────────────────────────────────────────────────────────

    public String getDisplayName()   { return displayName; }
    public double getPricePerNight() { return pricePerNight; }
    public int    getMaxGuests()     { return maxGuests; }
    public double getSurchargeRate() { return surchargeRate; }

    // ── Business Logic ─────────────────────────────────────────────────

    /**
     * Checks whether the requested number of guests exceeds
     * this room type's capacity.
     *
     * @param guests Number of guests.
     * @return {@code true} if the room can accommodate the guests.
     */
    public boolean canAccommodate(int guests) {
        return guests >= 1 && guests <= maxGuests;
    }

    /**
     * Calculates the premium surcharge amount for a given subtotal.
     * Standard rooms have no surcharge (rate = 0).
     *
     * @param subtotal The reservation subtotal before surcharge.
     * @return The surcharge amount in COP.
     */
    public double calculateSurcharge(double subtotal) {
        if (subtotal <= 0) {
            return 0.0;
        }
        return subtotal * surchargeRate;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
