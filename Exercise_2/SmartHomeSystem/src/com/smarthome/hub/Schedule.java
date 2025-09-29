package com.smarthome.hub;

public class Schedule {
    private final int deviceId;
    private final String time;
    private final String action;

    public Schedule(int deviceId, String time, String action) {
        this.deviceId = deviceId;
        this.time = time;
        this.action = action;
    }

    @Override
    public String toString() {
        return String.format("{device: %d, time: \"%s\", command: \"%s\"}", deviceId, time, action);
    }
}
