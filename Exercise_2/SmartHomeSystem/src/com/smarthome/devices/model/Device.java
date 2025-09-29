package com.smarthome.devices.model;

import com.smarthome.patterns.observer.Observer;
import com.smarthome.util.LoggerUtil;

/**
 * Abstract base class for all smart devices.
 * It implements both IDevice for its contract and Observer to react to changes.
 */
public abstract class Device implements IDevice, Observer {
    protected int id;
    protected String type;
    protected String status;

    public Device(int id, String type) {
        this.id = id;
        this.type = type;
    }

    @Override
    public int getId() {
        return id;
    }

    @Override
    public String getType() {
        return type;
    }

    /**
     * CORRECTED: This now correctly implements the simplified update() method.
     * In this version, a simple log is sufficient.
     */
    @Override
    public void update() {
        LoggerUtil.log("Device " + id + " (" + type + ") acknowledges a system update.");
    }
    
    // REMOVED: The abstract setInitialState method that was causing compilation errors.
}

