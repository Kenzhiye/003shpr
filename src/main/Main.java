package main;

import model.*;
import payment.*;
import delivery.*;
import notification.*;
import discount.*;

public class Main {
    public static void main(String[] args) {

        Order order = new Order();
        order.addItem(new OrderItem("Phone", 1, 800));
        order.addItem(new OrderItem("Headphones", 2, 100));

        order.setPayment(new CreditCardPayment());
        order.setDelivery(new CourierDelivery());

        DiscountCalculator discountCalculator = new DiscountCalculator();
        discountCalculator.addDiscount(new PercentageDiscount());

        double total = order.calculateTotal(discountCalculator);
        System.out.println("Total with discount: " + total);

        order.pay(total);
        order.deliver();

        INotification notification = new EmailNotification();
        notification.sendNotification("Your order has been processed!");
    }
}
