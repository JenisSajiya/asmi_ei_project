package com.example.library.observer;

/**
 * The Observer interface declares the update method, used by subjects.
 */
public interface Observer {
    void update(String bookName);
}