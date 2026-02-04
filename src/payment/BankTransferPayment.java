package payment;

public class BankTransferPayment implements IPayment {
    public void processPayment(double amount) {
        System.out.println("Paid via bank transfer: " + amount);
    }
}
