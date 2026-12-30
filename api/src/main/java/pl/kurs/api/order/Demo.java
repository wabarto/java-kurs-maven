package pl.kurs.api.order;

import java.lang.reflect.Proxy;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

// Tell, Don't Ask
public class Demo {

    public static void main(String[] args) {
//        var service = new ReservationService();
//        var reservation = new Reservation("100");
//
//        service.confirm(reservation);
//        System.out.println("first: " + reservation.getStatus());
//
//        service.confirm(reservation);
//        System.out.println("second: " + reservation.getStatus());

//        var other = new Reservation("R-100");
//        other.setStatus(ReservationStatus.CONFIRMED);
//        System.out.println(other.getConfirmedAt());


        AppConfigEager eager1 = AppConfigEager.getInstance();
        AppConfigEager eager2 = AppConfigEager.getInstance();

        System.out.println(eager1 == eager2);

        AppConfigLazy lazy1 = AppConfigLazy.getInstance();
        AppConfigLazy lazy2 = AppConfigLazy.getInstance();

        System.out.println(lazy1 == lazy2);


        AppConfigEnum enum1 = AppConfigEnum.INSTANCE;
        AppConfigEnum enum2 = AppConfigEnum.INSTANCE;
        System.out.println(enum1 == enum2);



        Email email = new Email.Builder()
                .from("test@gmail.com")
                .to("test@gmail.com")
                .subject("123")
                .body("Raport")
                .html(true)
                .attach("/raport.pdf")
                .build();

        System.out.println(email);


        ProxyUserRepository real = new DatabaseUserRepository();
        ProxyUserRepository cached = new CachingUserRepositoryProxy(real);
        ProxyUserRepository logged = new LoggingUserRepositoryProxy(cached);
        // logged -> cached -> real


        System.out.println("----first------");
        Optional<User> u1 = logged.findById(5L);

        System.out.println("-----second------");
        Optional<User> u2 = logged.findById(5L);


        ProxyUserRepository dynamic = (ProxyUserRepository) Proxy.newProxyInstance(
                ProxyUserRepository.class.getClassLoader(),
                new Class<?>[] { ProxyUserRepository.class },
                new TimingInvocationHandler(new DatabaseUserRepository()));

        dynamic.findById(5L);
        dynamic.findAll();


//        if (type.equals"SOMETHING1") {
//            total = price * quantity * 0.85;
//        } else if (type.equals("SOMETHING2")) {
//            total = price * qyantity * 0.90;
//        } else if (type.equals("SOMETHING3")) {
//            total = Math.max(price * quantity - 50, 0);
//        }


        DiscountStrategy noDiscount = (price, quantity) -> price * quantity;
        DiscountStrategy loyalty = (price, quantity) -> price * quantity * 0.90;
        DiscountStrategy vip = (price, quantity) -> price * quantity * 0.80;

        Map<String, DiscountStrategy> strategies = new LinkedHashMap<>();
        strategies.put("STANDARD", noDiscount);
        strategies.put("LOYALTY", loyalty);
        strategies.put("VIP", vip);

        double price = 49.99;
        int quantity = 12;

        for (Map.Entry<String, DiscountStrategy> entry : strategies.entrySet()) {
            PriceCalculator priceCalculator = new PriceCalculator(entry.getValue());
            System.out.println(priceCalculator.calculate(price, quantity));
        }


        OrderEventBus bus = new OrderEventBus();

        bus.subscribe("ORDER_PLACED", new EmailNotificationListener());
        bus.subscribe("ORDER_PLACED", new WarehouseListener());
        bus.subscribe("ORDER_PLACED", new AnalyticsListener());
        bus.subscribe("ORDER_CANCELLED", new EmailNotificationListener());

        OrderService orderService = new OrderService(bus);


        orderService.placeOrder(new Order(List.of()));
        orderService.cancelOrder(new Order(List.of()));

        buildChain().handle(new ApiRequest("/api", "token", "body", Map.of("Content-Type", "application/json")));


    }

    static RequestHandler buildChain () {
        RequestHandler auth = new AuthHandler();
        auth.setNext(new ContentTypeHandler())
                .setNext(new RateLimitHandler())
                .setNext(new BusinessHandler());

        return auth;
    }
}
