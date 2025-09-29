Library Management Notifications – Observer Pattern

Use Case
A library management system notifies registered members when a new book is added. Members can subscribe or unsubscribe from notifications, and all active subscribers receive updates automatically.

Design Pattern
Observer Pattern

Defines a one-to-many dependency between objects so that when one object (subject) changes state, all its dependents (observers) are notified.

How it Relates to the Use Case

Subject: Library maintains a list of books and notifies observers.

Observers: LibraryMember objects that receive notifications when a book is added.

Classes

Observer: Interface with method update(book).

LibraryMember: Implements Observer, receives notifications.

Library: Subject class that manages books and observer list.

LibraryApp: Main class for adding books and demonstrating observer updates.