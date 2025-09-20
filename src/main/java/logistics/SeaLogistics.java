package logistics;
// package for factory method classes

/** Concrete creator: SeaLogistics */
public final class SeaLogistics extends Logistics {

    @Override
    protected Transport createTransport() {
        return new Ship(); // factory method returns a Ship
    }
}