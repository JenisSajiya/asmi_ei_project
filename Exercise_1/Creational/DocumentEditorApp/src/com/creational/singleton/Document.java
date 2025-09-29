package com.creational.singleton;

/**
 * Represents a document in the editor.
 * It uses the Singleton Logger to record all actions.
 */
public class Document {
    private final String name;
    private String content;
    private final Logger logger = Logger.getInstance(); // Get the single logger instance

    public Document(String name) {
        this.name = name;
        this.content = ""; // Initialize with empty content
        logger.log("Created a new document: '" + name + "'");
    }

    public void open() {
        logger.log("Opened document: '" + name + "'. HashCode of Logger: " + logger.hashCode());
    }

    public void edit(String newContent) {
        this.content = newContent;
        logger.log("Edited document: '" + name + "'. New content: '" + newContent + "'");
    }

    public void save() {
        logger.log("Saved document: '" + name + "'. HashCode of Logger: " + logger.hashCode());
    }

    public String getName() {
        return name;
    }

    /**
     * Getter for the document's content.
     * @return The current content of the document.
     */
    public String getContent() {
        return content;
    }

    /**
     * Prints the current content of the document to the console.
     * This makes the 'content' field useful.
     */
    public void printContent() {
        System.out.println("\n--- Content of " + name + " ---");
        System.out.println(this.content.isEmpty() ? "[Document is empty]" : this.content);
        System.out.println("--------------------------");
        logger.log("Printed content of document: '" + name + "'");
    }
}
