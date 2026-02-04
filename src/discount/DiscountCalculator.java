package discount;

import java.util.ArrayList;
import java.util.List;

public class DiscountCalculator {
    private List<IDiscount> discounts = new ArrayList<>();

    public void addDiscount(IDiscount discount) {
        discounts.add(discount);
    }

    public double applyDiscount(double total) {
        double result = total;
        for (IDiscount discount : discounts) {
            result = discount.apply(result);
        }
        return result;
    }
}
