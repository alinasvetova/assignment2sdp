package logistics;
// package for factory method classes

/** Concrete creator: AirLogistics */
public final class AirLogistics extends Logistics {

    @Override
    protected Transport createTransport() {
        return new Plane(); // factory method returns a Plane
    }
}