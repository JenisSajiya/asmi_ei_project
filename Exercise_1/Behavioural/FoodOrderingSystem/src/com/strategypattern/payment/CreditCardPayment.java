package com.strategypattern.payment;

/**
 * A Concrete Strategy
 * Implements the payment algorithm using a Credit Card.
 */
public class CreditCardPayment implements PaymentStrategy {

    private final String name;
    private final String cardNumber;

    public CreditCardPayment(String name, String cardNumber) {
        this.name = name;
        this.cardNumber = cardNumber;
    }

    @Override
    public void pay(int amount) {
        System.out.println("Paying " + amount + " using Credit Card.");
        // Add actual credit card processing logic here
        System.out.println("Card Holder: " + name);
        System.out.println("Card Number: " + cardNumber.replaceAll("\\d(?=\\d{4})", "*")); // Mask card number
    }
}