package Q3_ocp;

public class studentDiscount implements discountStrategy {
    @Override
    public double applyDiscount(double price) {
        return price * 0.95;
    }
}
