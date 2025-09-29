Online Food Ordering System – Strategy Pattern

Use Case
This console-based application simulates an online food ordering system where customers can choose different payment methods (Credit Card, UPI, or PayPal) at checkout. The payment method is chosen at runtime, allowing flexibility for the user.

Design Pattern
Strategy Pattern

The Strategy Pattern defines a family of algorithms, encapsulates each one, and makes them interchangeable.

In this case, each payment method is a separate strategy.

How it Relates to the Use Case

Context: PaymentContext class that uses a chosen payment strategy.

Strategy Interface: PaymentStrategy defines a standard method pay(amount).

Concrete Strategies: CreditCardPayment, UPIPayment, and PayPalPayment.

Classes

PaymentStrategy: Interface for payment methods.

CreditCardPayment, UPIPayment, PayPalPayment: Implement different payment strategies.

PaymentContext: Uses a chosen payment strategy to process payment.

FoodOrderingApp: Main class where user selects payment method and places an order.