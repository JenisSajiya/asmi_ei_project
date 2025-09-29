package com.example.products;

public class Book implements Product {
    private final String name;
    private final double price;

    public Book(String name, double price) {
        this.name = name;
        this.price = price;
    }
    
    // Getters remain the same...
    @Override
    public String getName() { return name; }

    @Override
    public double getPrice() { return price; }

    @Override
    public void displayInfo() {
        // Updated output format
        System.out.println("Book Product Created: " + name + " - $" + String.format("%.1f", price));
    }
}