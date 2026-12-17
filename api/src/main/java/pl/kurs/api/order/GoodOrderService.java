package pl.kurs.api.order;

import java.math.BigDecimal;

// DRY - Don't repeat yourself
public class GoodOrderService {
    public BigDecimal calculateOrderTotal(Order order) {
        return order.items().stream()
                .map(this::calculateItemTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public BigDecimal calculateRefundAmount(Order order) {
        return calculateOrderTotal(order).multiply(new BigDecimal("0.90"));
    }


    private BigDecimal calculateItemTotal(OrderItem item) {
        BigDecimal base = item.price().multiply(BigDecimal.valueOf(item.quantity()));
        return item.discount().signum() > 0 ? base.multiply(BigDecimal.ONE.subtract(item.discount())) : base;
    }
}
