package com.smarthome.util;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.ConsoleHandler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

public class LoggerUtil {
    private static final Logger logger = Logger.getLogger(LoggerUtil.class.getName());

    static {
        logger.setUseParentHandlers(false); // Disable default console output
        ConsoleHandler handler = new ConsoleHandler();
        
        // Custom formatter to match the proxy's INFO log style
        handler.setFormatter(new SimpleFormatter() {
            private static final String FORMAT = "MMM dd, yyyy h:mm:ss a";
            private final SimpleDateFormat sdf = new SimpleDateFormat(FORMAT);

            @Override
            public synchronized String format(java.util.logging.LogRecord lr) {
                return String.format("%s %s %s%n%s: %s%n",
                        sdf.format(new Date(lr.getMillis())),
                        lr.getSourceClassName(),
                        lr.getSourceMethodName(),
                        lr.getLevel().getLocalizedName(),
                        lr.getMessage()
                );
            }
        });
        
        handler.setLevel(Level.ALL);
        logger.addHandler(handler);
        logger.setLevel(Level.INFO);
    }

    /**
     * Logs an informational message.
     * This is the one and only method for INFO level.
     * @param message The message to log.
     */
    public static void log(String message) {
        logger.info(message);
    }
}

