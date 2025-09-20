package logistics;
// package for transport classes

/** Concrete Transport: Truck */
public final class Truck implements Transport {

    @Override
    public String type() {
        return "Truck"; // returns the type name
    }

    @Override
    public double costPerKm() {
        return 1.5; // cost per km for truck
    }

    @Override
    public double maxLoadKg() {
        return 10_000; // max load is 10 tons
    }
}