package Q3_ocp;

public class newYearSaleDiscount implements discountStrategy {
    @Override
    public double applyDiscount(double price) {
        return price * 0.5;
    }

}
