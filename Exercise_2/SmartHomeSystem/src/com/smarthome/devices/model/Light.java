package com.smarthome.devices.model;

public class Light extends Device {
    public Light(int id, String initialStatus) {
        super(id, "Light");
        this.status = initialStatus.equalsIgnoreCase("on") ? "On" : "Off";
    }

    @Override
    public void turnOn() { status = "On"; }

    @Override
    public void turnOff() { status = "Off"; }

    @Override
    public String getStatus() { return String.format("Light %d is %s", id, status); }
}

