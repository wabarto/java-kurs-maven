package pl.kurs.api.order;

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



    }
}
