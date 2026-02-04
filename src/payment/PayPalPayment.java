package payment;

public class PayPalPayment implements IPayment {
    public void processPayment(double amount) {
        System.out.println("Paid via PayPal: " + amount);
    }
}
