package com.creational.singleton;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * The Logger class is a Singleton.
 * It ensures only one instance of the logger is created and provides a global
 * point of access to it for logging application events.
 */
public class Logger {

    // The single, static instance of the Logger.
    private static Logger instance;
    private final List<String> logMessages;
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    // Private constructor prevents instantiation from other classes.
    private Logger() {
        logMessages = new ArrayList<>();
    }

    /**
     * Provides the global point of access to the Logger instance.
     * It's synchronized to be thread-safe.
     *
     * @return The single instance of the Logger.
     */
    public static synchronized Logger getInstance() {
        if (instance == null) {
            instance = new Logger();
        }
        return instance;
    }

    /**
     * Adds a log message with a timestamp.
     *
     * @param message The message to log.
     */
    public void log(String message) {
        String timestamp = LocalDateTime.now().format(formatter);
        String logEntry = "[" + timestamp + "] " + message;
        logMessages.add(logEntry);
        System.out.println("LOGGED: " + logEntry); // Also print to console for immediate feedback
    }

    /**
     * Displays all recorded logs.
     */
    public void printLogs() {
        System.out.println("\n--- Full Action Log ---");
        for (String log : logMessages) {
            System.out.println(log);
        }
        System.out.println("-----------------------");
    }
}