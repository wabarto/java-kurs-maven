package pl.kurs.api.order;

import java.math.BigDecimal;

public class BadOrderService {

    public BigDecimal calculateOrderTotal(Order order) {
        BigDecimal total = BigDecimal.ZERO;
        for (OrderItem orderItem : order.items()) {
            BigDecimal itemTotal = orderItem.price().multiply(BigDecimal.valueOf(orderItem.quantity()));
            if (orderItem.discount().signum() > 0) {
                itemTotal = itemTotal.multiply(BigDecimal.ONE.subtract(orderItem.discount()));
            }
            total = total.add(itemTotal);
        }
        return total;
    }

    public BigDecimal calculateRefundAmount(Order order) {
        BigDecimal total = BigDecimal.ZERO;
        for (OrderItem orderItem : order.items()) {
            BigDecimal itemTotal = orderItem.price().multiply(BigDecimal.valueOf(orderItem.quantity()));
            if (orderItem.discount().signum() > 0) {
                itemTotal = itemTotal.multiply(BigDecimal.ONE.subtract(orderItem.discount()));
            }
            total = total.add(itemTotal);
        }
        return total.multiply(new BigDecimal("0.90"));
    }
}
