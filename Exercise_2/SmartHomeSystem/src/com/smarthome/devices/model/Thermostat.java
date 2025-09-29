package com.smarthome.devices.model;

public class Thermostat extends Device {
    private int temperature;

    public Thermostat(int id, int initialTemperature) {
        super(id, "Thermostat");
        this.temperature = initialTemperature;
        this.status = "active";
    }

    // IMPROVEMENT: Allows temperature to be changed.
    public void setTemperature(int temperature) {
        this.temperature = temperature;
    }
    
    public int getTemperature() {
        return this.temperature;
    }

    @Override
    public void turnOn() { status = "active"; }

    @Override
    public void turnOff() { status = "idle"; }

    @Override
    public String getStatus() {
        return String.format("Thermostat is set to %d degrees", temperature);
    }
}
