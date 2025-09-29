package com.smarthome.patterns.observer;

/**
 * The Observer interface, which all concrete observers (devices) must implement.
 */
public interface Observer {
    /**
     * The update method called by the Subject when its state changes.
     * CORRECTED: This now correctly takes no arguments.
     */
    void update();
}

