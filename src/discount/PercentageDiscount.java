package discount;

public class PercentageDiscount implements IDiscount {
    public double apply(double total) {
        return total * 0.9; // 10%
    }
}
