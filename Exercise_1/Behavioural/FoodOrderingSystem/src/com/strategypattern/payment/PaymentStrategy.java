package com.strategypattern.payment;

/**
 * The Strategy Interface
 * Declares a method for a specific algorithm. All concrete strategies must implement this interface.
 */
public interface PaymentStrategy {
    void pay(int amount);
}