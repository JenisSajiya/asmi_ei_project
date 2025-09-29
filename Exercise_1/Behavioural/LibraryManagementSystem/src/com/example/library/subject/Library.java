package com.example.library.subject;

import com.example.library.observer.Observer;
import java.util.ArrayList;
import java.util.List;

/**
 * ConcreteSubject: Manages state and notifies observers on change.
 */
public class Library implements Subject {
    private final List<Observer> observers = new ArrayList<>();
    private String latestBook;

    /**
     * Adds a new book and notifies all registered observers.
     */
    public void addBook(String bookName) {
        this.latestBook = bookName;
        System.out.println("\n-------------------------------------------");
        System.out.println("Library added '" + bookName + "'. Notifying members...");
        System.out.println("-------------------------------------------");
        notifyObservers();
    }

    @Override
    public void registerObserver(Observer o) {
        observers.add(o);
    }

    @Override
    public void unregisterObserver(Observer o) {
        observers.remove(o);
    }

    @Override
    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(latestBook);
        }
    }
}