package com.example.app;

import com.example.factory.ProductFactory;
import com.example.products.Product;
import java.util.InputMismatchException;
import java.util.Scanner;

public class EcommerceApp {

    public static void main(String[] args) {
        // try-with-resources ensures the Scanner is closed automatically.
        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.print("\nEnter product type (electronics/clothing/book) or 'exit' to quit: ");
                String type = scanner.nextLine();

                if ("exit".equalsIgnoreCase(type)) {
                    System.out.println("Exiting application. Goodbye!");
                    break;
                }

                try {
                    System.out.print("Enter product name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter product price: ");
                    double price = scanner.nextDouble();
                    scanner.nextLine(); // Consume the leftover newline character

                    // The client passes all details to the factory.
                    Product product = ProductFactory.createProduct(type, name, price);
                    
                    if (product != null) {
                        product.displayInfo();
                    }
                    
                } catch (IllegalArgumentException e) {
                    System.err.println("Error: " + e.getMessage());
                } catch (InputMismatchException e) {
                    System.err.println("Error: Invalid price. Please enter a valid number.");
                    scanner.nextLine(); // Clear the invalid input from the scanner
                }
            }
        }
    }
}