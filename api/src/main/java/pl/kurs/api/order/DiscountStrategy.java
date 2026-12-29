package pl.kurs.api.order;

@FunctionalInterface
public interface DiscountStrategy {
    double apply(double price, int quantity);
}
