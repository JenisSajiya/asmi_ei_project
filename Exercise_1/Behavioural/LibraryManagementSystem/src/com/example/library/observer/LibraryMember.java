package com.example.library.observer;

/**
 * ConcreteObserver: Receives notifications from the Library.
 */
public class LibraryMember implements Observer {
    private String memberName;

    public LibraryMember(String memberName) {
        this.memberName = memberName;
    }

    @Override
    public void update(String bookName) {
        // Defines the action to be taken on notification
        System.out.println(">>> Hey " + memberName + "! A new book is available: '" + bookName + "'");
    }
}