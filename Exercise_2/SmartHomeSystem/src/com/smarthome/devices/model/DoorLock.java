package com.smarthome.devices.model;

public class DoorLock extends Device {
    public DoorLock(int id, String initialStatus) {
        super(id, "Door");
        this.status = initialStatus.equalsIgnoreCase("locked") ? "Locked" : "Unlocked";
    }

    @Override
    public void turnOn() { status = "Locked"; }

    @Override
    public void turnOff() { status = "Unlocked"; }

    @Override
    public String getStatus() { return String.format("Door is %s", status); }
}

