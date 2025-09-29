E-commerce Product Factory – Factory Method

Use Case
In an e-commerce application, users can browse and purchase different product categories such as Electronics, Clothing, and Books. Instead of creating objects directly, the system uses a factory to create product instances dynamically.

Design Pattern
Factory Method Pattern

Defines an interface for creating objects but lets subclasses decide which class to instantiate.

How it Relates to the Use Case

ProductFactory decides which type of product (Electronics, Clothing, Book) to create based on input.

Makes it easier to add new product categories later.

Classes

Product: Abstract class with common attributes like name, price.

Electronics, Clothing, Book: Concrete product classes.

ProductFactory: Factory class for creating product objects.

EcommerceApp: Main class simulating product browsing and creation.