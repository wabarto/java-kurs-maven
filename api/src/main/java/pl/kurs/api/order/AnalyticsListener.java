package pl.kurs.api.order;

public class AnalyticsListener implements OrderEventListener{
    @Override
    public void onEvent(OrderEvent event) {
        System.out.println("ANALYTICS: " + event.orderId());
    }
}
