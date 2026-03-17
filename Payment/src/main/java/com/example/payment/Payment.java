package com.example.payment;

public class Payment {

    public static void main(String[] args) {
        System.out.println("=== Payment Processing System (Factory Method Pattern) ===\n");

        PaymentFactory creditCardFactory = new CreditCardFactory();
        PaymentFactory paypalFactory = new PayPalFactory();
        PaymentFactory cashFactory = new CashFactory();

        creditCardFactory.processPayment(150.00);
        paypalFactory.processPayment(89.99);
        cashFactory.processPayment(45.50);
    }
}
