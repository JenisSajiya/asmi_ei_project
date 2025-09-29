package com.example.library.subject;

import com.example.library.observer.Observer;

/**
 * The Subject interface declares methods for managing subscribers.
 */
public interface Subject {
    void registerObserver(Observer o);
    void unregisterObserver(Observer o);
    void notifyObservers();
}