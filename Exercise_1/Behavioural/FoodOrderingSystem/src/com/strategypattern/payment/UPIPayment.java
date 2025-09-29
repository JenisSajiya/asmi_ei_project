package com.strategypattern.payment;

/**
 * A Concrete Strategy
 * Implements the payment algorithm using UPI.
 */
public class UPIPayment implements PaymentStrategy {

    private final String upiId;

    public UPIPayment(String upiId) {
        this.upiId = upiId;
    }

    @Override
    public void pay(int amount) {
        System.out.println("Paying ₹" + amount + " using UPI.");
        // Add actual UPI processing logic here
        System.out.println("UPI ID: " + upiId);
    }
}