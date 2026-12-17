package pl.kurs.api.order;

import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class Reservation {
    private final String id;
    private ReservationStatus status = ReservationStatus.PENDING;
    private LocalDateTime confirmedAt;

    public Reservation(String id) {
        this.id = id;
    }

    public void confirm() {
        if (status != ReservationStatus.PENDING) {
            throw new IllegalStateException("You can't confirm reservation");
        }
        this.status = ReservationStatus.CONFIRMED;
        this.confirmedAt = LocalDateTime.now();
    }


}
