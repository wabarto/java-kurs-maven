package pl.kurs.api.order;

public class EmailNotificationListener implements OrderEventListener {

    @Override
    public void onEvent(OrderEvent event) {
        if (event instanceof OrderPlaced) {
            System.out.println("EMAIL: confirmation");
        }
        if (event instanceof OrderCancelled) {
            System.out.println("EMAIL: cancelled");
        }
    }
}
