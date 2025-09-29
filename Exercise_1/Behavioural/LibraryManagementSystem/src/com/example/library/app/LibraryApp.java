package com.example.library.app;

import com.example.library.observer.LibraryMember;
import com.example.library.subject.Library;
import java.util.Scanner;

/**
 * Main application class to demonstrate the Observer Pattern with dynamic user input.
 */
public class LibraryApp {
    public static void main(String[] args) {
        // 1. Create the Subject (The Library)
        Library library = new Library();

        // 2. Create Observers (Library Members)
        LibraryMember member1 = new LibraryMember("Sathya");
        LibraryMember member2 = new LibraryMember("Priya");
        
        // 3. Register observers with the subject
        library.registerObserver(member1);
        library.registerObserver(member2);
        
        System.out.println("Library notification system is active. Sathya and Priya are subscribed.");

        // 4. Use try-with-resources to automatically manage the Scanner
        try (Scanner scanner = new Scanner(System.in)) {
            // 5. Loop to continuously accept new book names
            while (true) {
                System.out.print("\nEnter a book name to add (or type 'exit' to quit): ");
                String bookName = scanner.nextLine();

                // Check for exit condition
                if ("exit".equalsIgnoreCase(bookName)) {
                    break;
                }
                
                // If input is not empty, add the book, which triggers notifications
                if (bookName != null && !bookName.trim().isEmpty()) {
                    library.addBook(bookName);
                } else {
                    System.out.println("Please enter a valid book name.");
                }
            }
        } // The scanner is automatically closed here
        
        // 6. Clean up message
        System.out.println("\nShutting down the system. Goodbye!");
    }
}
