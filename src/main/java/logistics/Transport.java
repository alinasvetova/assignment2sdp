package logistics;
// package (folder) where this interface is located

/**
 * Transport is the common interface for all delivery vehicles.
 */
public interface Transport {

    /** @return type name of the transport (e.g., "Truck") */
    String type();  // method returns the name of the transport

    /** @return cost per kilometer for this transport */
    double costPerKm(); // method returns price per 1 km

    /** @return maximum allowed load in kilograms */
    double maxLoadKg(); // method returns maximum load capacity

    /**
     * Default method with ready implementation.
     * Calculates a delivery description:
     * cost = distance * costPerKm.
     */
    default String deliver(String item, double distanceKm, double weightKg) {
        validate(weightKg); // check weight before calculation
        double cost = distanceKm * costPerKm(); // compute delivery cost
        return "Delivery by " + type()
                + ": item='" + item
                + "', distance=" + distanceKm + " km"
                + ", weight=" + weightKg + " kg"
                + ", cost=" + String.format("%.2f", cost);
        // return final delivery message
    }

    /**
     * Validation method (private).
     * Ensures weight is not negative and does not exceed maxLoadKg.
     */
    private void validate(double weightKg) {
        if (weightKg < 0)
            throw new IllegalArgumentException("Weight cannot be negative");
        if (weightKg > maxLoadKg()) {
            throw new IllegalArgumentException("Weight exceeds max load for " + type());
        }
    }
}