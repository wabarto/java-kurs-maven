package pl.kurs.api.order;

public class ContentTypeHandler extends RequestHandler {
    @Override
    public void handle(ApiRequest request) {
        if (!request.isJson()) {
            System.out.println("415");
            return;
        }
        passToNext(request);
    }
}
