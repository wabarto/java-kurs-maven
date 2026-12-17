package pl.kurs.api.order;

import java.util.List;

public record Order(List<OrderItem> items) {
}
