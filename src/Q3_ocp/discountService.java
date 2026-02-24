package Q3_ocp;

public class discountService {
    private discountStrategy strategy;

    public discountService(discountStrategy strategy) {
        this.strategy = strategy;
    }

    public double applyDiscount(double price) {
        return strategy.applyDiscount(price);
    }
}
