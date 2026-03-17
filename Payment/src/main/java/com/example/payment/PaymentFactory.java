package com.example.payment;

public abstract class PaymentFactory {
    public abstract PaymentMethod createPaymentMethod();

    public void processPayment(double amount) {
        PaymentMethod method = createPaymentMethod();
        method.pay(amount);
    }
}
