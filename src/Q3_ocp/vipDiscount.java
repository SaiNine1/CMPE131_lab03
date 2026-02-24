package Q3_ocp;

public class vipDiscount implements discountStrategy {
    @Override
    public double applyDiscount(double price) {
        return price * 0.8;
    }

}
