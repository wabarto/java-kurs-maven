package pl.kurs.api.order;

public class OrderService {

    private final OrderEventBus bus;

    public OrderService(OrderEventBus bus) {
        this.bus = bus;
    }

    public void placeOrder(Order order) {
        bus.publish(new OrderPlaced("1", "2", 3));
    }

    public void cancelOrder(Order order) {
        bus.publish(new OrderCancelled("1", "2"));
    }

    public void refundOrder(Order order) {
        bus.publish(new OrderRefunded("1", 2));
    }
}
