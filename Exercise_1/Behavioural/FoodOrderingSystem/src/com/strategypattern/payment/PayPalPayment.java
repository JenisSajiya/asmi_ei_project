package com.strategypattern.payment;

/**
 * A Concrete Strategy
 * Implements the payment algorithm using PayPal.
 */
public class PayPalPayment implements PaymentStrategy {

    private final String email;

    public PayPalPayment(String email) {
        this.email = email;
    }

    @Override
    public void pay(int amount) {
        System.out.println("Paying ₹" + amount + " using PayPal.");
        // Add actual PayPal processing logic here
        System.out.println("PayPal Email: " + email);
    }
}