package pl.kurs.api.order;

// Tell, Don't Ask
public class Demo {
    public static void main(String[] args) {
        var service = new ReservationService();
        var reservation = new Reservation("100");

        service.confirm(reservation);
        System.out.println("first: " + reservation.getStatus());

        service.confirm(reservation);
        System.out.println("second: " + reservation.getStatus());

//        var other = new Reservation("R-100");
//        other.setStatus(ReservationStatus.CONFIRMED);
//        System.out.println(other.getConfirmedAt());

    }
}
