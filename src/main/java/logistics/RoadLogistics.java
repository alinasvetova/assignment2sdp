package logistics;
// package for factory method classes

/** Concrete creator: RoadLogistics */
public final class RoadLogistics extends Logistics {

    @Override
    protected Transport createTransport() {
        return new Truck(); // factory method returns a Truck
    }
}