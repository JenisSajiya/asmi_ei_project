package com.creational.singleton;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

/**
 * The main application class that simulates a multi-document editor with a guided workflow.
 * This version is refactored to be completely null-safe.
 */
public class EditorApp {
    public static void main(String[] args) {
        Logger appLogger = Logger.getInstance();
        appLogger.log("Application started. HashCode of Logger: " + appLogger.hashCode());

        try (Scanner scanner = new Scanner(System.in)) {
            List<Document> documents = new ArrayList<>();
            boolean isRunning = true;

            System.out.println("Welcome to the Document Editor!");
            
            // --- REFACTORED STARTUP ---
            // Force the creation of the first document BEFORE the main loop starts.
            // This guarantees 'currentDocument' is never null inside the loop.
            Document currentDocument = createNewDocument(scanner, documents);

            while (isRunning) {
                displayFileExplorer(documents, currentDocument);

                // Now, we can safely call getName() because currentDocument is guaranteed to have a value.
                System.out.println("\n--- Actions for '" + currentDocument.getName() + "' ---");
                System.out.println("1. Edit Document");
                System.out.println("2. Save Document");
                System.out.println("3. Print Document Content");
                System.out.println("4. Switch Document");
                System.out.println("5. Create New Document");
                System.out.println("6. Exit");
                System.out.print("Enter your choice: ");

                try {
                    int choice = scanner.nextInt();
                    scanner.nextLine(); // Consume newline

                    switch (choice) {
                        case 1 -> {
                            System.out.print("Enter new text content: ");
                            String content = scanner.nextLine();
                            currentDocument.edit(content);
                        }
                        case 2 -> currentDocument.save();
                        case 3 -> currentDocument.printContent();
                        case 4 -> {
                            if (documents.size() > 1) {
                                currentDocument = switchActiveDocument(scanner, documents);
                            } else {
                                System.out.println("No other documents to switch to.");
                            }
                        }
                        case 5 -> currentDocument = createNewDocument(scanner, documents);
                        case 6 -> {
                            isRunning = false;
                            appLogger.log("Application shutdown.");
                            System.out.println("Exiting application...");
                        }
                        default -> System.out.println("Invalid choice. Please enter a valid number.");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Error: Invalid input. Please enter a number.");
                    scanner.nextLine(); // Clear invalid input
                }
            }
        }
    }
    
    /**
     * Prompts the user for a filename, creates a new document, and adds it to the list.
     * @return The newly created Document.
     */
    private static Document createNewDocument(Scanner scanner, List<Document> documents) {
        System.out.print("\nEnter name for the new document (e.g., report.txt): ");
        String docName = scanner.nextLine();
        while (docName.trim().isEmpty()) {
            System.out.print("Document name cannot be empty. Please enter a valid name: ");
            docName = scanner.nextLine();
        }
        
        Document newDoc = new Document(docName);
        documents.add(newDoc);
        System.out.println("Document '" + docName + "' created.");
        return newDoc;
    }

    /**
     * Displays a list of all documents, highlighting the active one.
     */
    private static void displayFileExplorer(List<Document> documents, Document activeDoc) {
        System.out.println("\n========================");
        System.out.println("||   FILE EXPLORER    ||");
        System.out.println("========================");
        for (Document doc : documents) {
            String prefix = doc == activeDoc ? " > " : "   ";
            System.out.println(prefix + doc.getName());
        }
        System.out.println("========================");
    }

    /**
     * Prompts the user to switch to a different document from the list.
     * @return The newly selected Document.
     */
    private static Document switchActiveDocument(Scanner scanner, List<Document> documents) {
        System.out.println("\nSelect a document to switch to:");
        for (int i = 0; i < documents.size(); i++) {
            System.out.println((i + 1) + ". " + documents.get(i).getName());
        }

        while (true) {
            System.out.print("Enter number: ");
            try {
                int docIndex = scanner.nextInt() - 1;
                scanner.nextLine(); // Consume newline
                if (docIndex >= 0 && docIndex < documents.size()) {
                    Document selectedDoc = documents.get(docIndex);
                    System.out.println("Switched to document: '" + selectedDoc.getName() + "'");
                    return selectedDoc;
                } else {
                    System.out.println("Invalid number. Please try again.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine();
            }
        }
    }
}

