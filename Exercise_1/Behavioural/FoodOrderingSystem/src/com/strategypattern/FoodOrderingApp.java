package com.strategypattern;

import com.strategypattern.context.PaymentContext;
import com.strategypattern.payment.CreditCardPayment;
import com.strategypattern.payment.PayPalPayment;
import com.strategypattern.payment.PaymentStrategy;
import com.strategypattern.payment.UPIPayment;
import java.util.Scanner;

public class FoodOrderingApp {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            PaymentContext paymentContext = new PaymentContext();

            // Ask the user for the order amount dynamically
            System.out.print("Please enter the order total amount: ");
            int orderAmount = scanner.nextInt();
            scanner.nextLine(); // Important: This consumes the newline character

            System.out.println("Your order total is: " + orderAmount);
            System.out.println("Please select a payment method:");
            System.out.println("1. Credit Card");
            System.out.println("2. UPI");
            System.out.println("3. PayPal");
            System.out.print("Enter your choice (1/2/3): ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume the leftover newline character

            PaymentStrategy selectedStrategy;

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter card holder name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter card number: ");
                    String cardNumber = scanner.nextLine();
                    selectedStrategy = new CreditCardPayment(name, cardNumber);
                }
                case 2 -> {
                    System.out.print("Enter UPI ID: ");
                    String upiId = scanner.nextLine();
                    selectedStrategy = new UPIPayment(upiId);
                }
                case 3 -> {
                    System.out.print("Enter PayPal email: ");
                    String email = scanner.nextLine();
                    selectedStrategy = new PayPalPayment(email);
                }
                default -> {
                    System.out.println("Invalid choice. Exiting.");
                    return;
                }
            }

            // Set the chosen payment strategy in the context
            paymentContext.setPaymentStrategy(selectedStrategy);

            // Execute the payment
            System.out.println("\n--- Processing Payment ---");
            paymentContext.executePayment(orderAmount);
            System.out.println("------------------------\n");
            System.out.println("Thank you for your order!");

        } // The scanner is automatically closed here
    }
}