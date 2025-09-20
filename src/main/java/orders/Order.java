package orders;
// package for order data

/**
 * Simple data holder for an order.
 * (Java 16+ record makes it short and immutable)
 */
public record Order(String item, double distanceKm, double weightKg) {
    // item: name of product
    // distanceKm: distance in kilometers
    // weightKg: cargo weight
}