package com.smarthome.patterns.proxy;

import com.smarthome.devices.model.IDevice;
import com.smarthome.util.LoggerUtil;

/**
 * Proxy Pattern: Provides a surrogate or placeholder for another object to control access to it.
 * Here, it adds logging before delegating the call to the real device.
 */
public class DeviceProxy implements IDevice {
    private final IDevice realDevice;

    // The old, incorrect logger variable has been REMOVED.

    public DeviceProxy(IDevice realDevice) {
        this.realDevice = realDevice;
    }

    @Override
    public void turnOn() {
        // *** THE FIX IS HERE: Directly call our static log method ***
        LoggerUtil.log("Accessing device " + realDevice.getId() + " to turn ON.");
        realDevice.turnOn();
    }

    @Override
    public void turnOff() {
        // *** THE FIX IS HERE: Directly call our static log method ***
        LoggerUtil.log("Accessing device " + realDevice.getId() + " to turn OFF.");
        realDevice.turnOff();
    }

    @Override
    public String getStatus() {
        // *** THE FIX IS HERE: Directly call our static log method ***
        LoggerUtil.log("Accessing device " + realDevice.getId() + " to get status.");
        return realDevice.getStatus();
    }

    @Override
    public int getId() {
        return realDevice.getId();
    }
    
    @Override
    public String getType() {
        return realDevice.getType();
    }
    
    // Allows access to the underlying device for specific operations like setting temperature
    public IDevice getRealDevice() {
        return realDevice;
    }
}

