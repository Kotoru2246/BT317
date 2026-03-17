package com.example.payment;

public class CashFactory extends PaymentFactory {
    @Override
    public PaymentMethod createPaymentMethod() {
        return new CashPayment();
    }
}
