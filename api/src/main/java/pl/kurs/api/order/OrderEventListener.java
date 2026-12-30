package pl.kurs.api.order;

@FunctionalInterface
public interface OrderEventListener {
    void onEvent(OrderEvent event);
}
