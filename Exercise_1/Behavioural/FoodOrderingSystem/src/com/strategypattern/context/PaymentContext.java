package com.strategypattern.context;

import com.strategypattern.payment.PaymentStrategy;

public class PaymentContext {

    private PaymentStrategy paymentStrategy;

    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public void executePayment(int amount) {
        if (paymentStrategy == null) {
            System.out.println("Please select a payment method first.");
            return;
        }
        paymentStrategy.pay(amount);
    }
}