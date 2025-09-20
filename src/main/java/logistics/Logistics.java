package logistics;
// package for factory method classes

import orders.Order;
// we will create Order class later in package 'orders'

/**
 * Abstract creator in Factory Method pattern.
 * Defines the process template for delivery.
 */
public abstract class Logistics {

    /**
     * Template method: takes an order,
     * creates transport via factory method,
     * and calls deliver().
     */
    public String process(Order order) {
        Transport transport = createTransport(); // factory method
        return transport.deliver(order.item(), order.distanceKm(), order.weightKg());
    }

    /**
     * Factory Method: subclasses will override this
     * to create specific transport.
     */
    protected abstract Transport createTransport();
}