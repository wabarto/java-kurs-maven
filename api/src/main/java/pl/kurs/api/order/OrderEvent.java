package pl.kurs.api.order;

public interface OrderEvent {
    String orderId();
    String type();
}
