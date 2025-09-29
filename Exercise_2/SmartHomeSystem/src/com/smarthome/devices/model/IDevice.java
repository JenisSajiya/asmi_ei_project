package com.smarthome.devices.model;

/**
 * Interface defining the common contract for all smart devices.
 * This is crucial for the Proxy pattern, allowing the proxy and real object
 * to be used interchangeably.
 */
public interface IDevice {
    void turnOn();
    void turnOff();
    String getStatus();
    int getId();
    String getType();
}
