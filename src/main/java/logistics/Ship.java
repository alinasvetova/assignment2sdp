package logistics;
// package for transport classes

/** Concrete Transport: Ship */
public final class Ship implements Transport {

    @Override
    public String type() {
        return "Ship"; // returns the type name
    }

    @Override
    public double costPerKm() {
        return 0.9; // cheaper per km for bulk transport
    }

    @Override
    public double maxLoadKg() {
        return 200_000; // very large capacity (200 tons)
    }
}