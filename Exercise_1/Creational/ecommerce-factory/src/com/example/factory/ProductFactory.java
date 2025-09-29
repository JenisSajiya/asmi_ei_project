package com.example.factory;

import com.example.products.Book;
import com.example.products.Clothing;
import com.example.products.Electronics;
import com.example.products.Product;

public class ProductFactory {

    /**
     * Creates a product based on type, name, and price using a modern switch expression.
     * The factory passes the client-provided details to the product constructor.
     */
    public static Product createProduct(String type, String name, double price) {
        if (type == null || type.isEmpty()) {
            return null;
        }

        // This is the updated 'rule' switch expression (also called an enhanced switch).
        // It uses '->' (arrow) labels, removes the need for 'break', 
        // and returns a value directly.
        return switch (type.toUpperCase()) {
            case "ELECTRONICS" -> new Electronics(name, price);
            case "CLOTHING"    -> new Clothing(name, price);
            case "BOOK"        -> new Book(name, price);
            default            -> throw new IllegalArgumentException("Unknown product type: " + type);
        };
    }
}