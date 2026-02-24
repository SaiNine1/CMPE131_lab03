package Q3_ocp;

public class RegularDiscount implements discountStrategy {
    @Override
    public double applyDiscount(double price) {
        return price * 0.9;
    }   
}
    