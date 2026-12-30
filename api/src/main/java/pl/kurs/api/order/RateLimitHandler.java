package pl.kurs.api.order;

public class RateLimitHandler extends RequestHandler {
    @Override
    public void handle(ApiRequest request) {
        System.out.println("RATE LIMIT HANDLER");
        passToNext(request);
    }
}
