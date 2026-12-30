package pl.kurs.api.order;

public class BusinessHandler extends RequestHandler {
    @Override
    public void handle(ApiRequest request) {
        System.out.println("BUSINESS PROCESSING");
    }
}
