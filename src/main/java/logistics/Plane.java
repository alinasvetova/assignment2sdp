package logistics;
// package for transport classes

/** Concrete Transport: Plane */
public final class Plane implements Transport {

    @Override
    public String type() {
        return "Plane"; // returns the type name
    }

    @Override
    public double costPerKm() {
        return 4.2; // most expensive per km (fast delivery)
    }

    @Override
    public double maxLoadKg() {
        return 50_000; // cargo plane capacity
    }
}