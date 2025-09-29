package com.smarthome.hub;

import com.smarthome.devices.model.*;
import com.smarthome.devices.factory.DeviceFactory;
import com.smarthome.patterns.observer.Observer;
import com.smarthome.patterns.observer.Subject;
import com.smarthome.patterns.proxy.DeviceProxy;
import com.smarthome.util.exceptions.DeviceNotFoundException;
import com.smarthome.util.LoggerUtil;
import java.util.*;
import java.util.stream.Collectors;

public class SmartHomeHub extends Subject {
    private final Map<Integer, DeviceProxy> devices = new HashMap<>();
    private final List<Schedule> schedules = new ArrayList<>();
    private final List<Trigger> triggers = new ArrayList<>();
    private int nextDeviceId = 1;

    public int getNextDeviceId() { return nextDeviceId; }

    public void addDevice(String type, Map<String, String> properties) {
        Device newDevice = DeviceFactory.createDevice(nextDeviceId, type, properties);
        if (newDevice != null) {
            DeviceProxy proxy = new DeviceProxy(newDevice);
            devices.put(nextDeviceId, proxy);
            attach(newDevice);
            LoggerUtil.log(String.format("%s with ID %d added.", newDevice.getType(), nextDeviceId));
            nextDeviceId++;
        }
    }

    public void removeDevice(int id) throws DeviceNotFoundException {
        DeviceProxy proxy = getDeviceProxy(id);
        detach((Observer) proxy.getRealDevice());
        devices.remove(id);
        LoggerUtil.log(String.format("Device with ID %d removed.", id));
    }

    public void turnOnDevice(int id) throws DeviceNotFoundException { getDeviceProxy(id).turnOn(); }
    public void turnOffDevice(int id) throws DeviceNotFoundException { getDeviceProxy(id).turnOff(); }
    public void addSchedule(int deviceId, String time, String action) { schedules.add(new Schedule(deviceId, time, action)); }
    public void addTrigger(String condition, String action) { triggers.add(new Trigger(condition, action)); }
    public DeviceProxy getDeviceProxy(int id) throws DeviceNotFoundException {
        return Optional.ofNullable(devices.get(id))
            .orElseThrow(() -> new DeviceNotFoundException("Device with ID " + id + " not found."));
    }

    public void setThermostatTemperature(int id, int temperature) throws DeviceNotFoundException, IllegalArgumentException {
        IDevice device = getDeviceProxy(id).getRealDevice();
        if (device instanceof Thermostat thermostat) {
            thermostat.setTemperature(temperature);
            LoggerUtil.log("Temperature for device " + id + " set to " + temperature + ".");
            evaluateAndExecuteTriggers();
        } else {
            throw new IllegalArgumentException("Device with ID " + id + " is not a thermostat.");
        }
    }
    
    private void evaluateAndExecuteTriggers() {
        findFirstThermostat().ifPresent(thermostat -> {
            for (Trigger trigger : triggers) {
                if (isTriggerConditionMet(trigger.getCondition(), thermostat)) {
                    executeTriggerAction(trigger.getAction());
                }
            }
        });
    }

    private Optional<Thermostat> findFirstThermostat() {
        return devices.values().stream()
            .map(DeviceProxy::getRealDevice)
            .filter(Thermostat.class::isInstance)
            .map(Thermostat.class::cast)
            .findFirst();
    }

    private boolean isTriggerConditionMet(String condition, Thermostat thermostat) {
        try {
            String[] parts = condition.split(" ");
            if (parts.length != 3 || !parts[0].equalsIgnoreCase("temperature")) return false;
            int conditionTemp = Integer.parseInt(parts[2]);
            return switch (parts[1]) {
                case ">" -> thermostat.getTemperature() > conditionTemp;
                case "<" -> thermostat.getTemperature() < conditionTemp;
                case "==" -> thermostat.getTemperature() == conditionTemp;
                default -> false;
            };
        } catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
            LoggerUtil.log("Could not parse trigger condition: " + condition);
            // FIX for Ln 91, Col 15
            e.printStackTrace();
            return false;
        }
    }
    
    private void executeTriggerAction(String action) {
        try {
            String command = action.substring(0, action.indexOf('('));
            int deviceId = Integer.parseInt(action.substring(action.indexOf('(') + 1, action.indexOf(')')));
            
            LoggerUtil.log("TRIGGER FIRED: Condition met. Executing action: " + action);
            switch (command) {
                case "turnOn" -> turnOnDevice(deviceId);
                case "turnOff" -> turnOffDevice(deviceId);
            }
        } catch (DeviceNotFoundException | StringIndexOutOfBoundsException | NumberFormatException e) {
            LoggerUtil.log("Could not execute trigger action: " + action);
            // FIX for Ln 109, Col 15
            e.printStackTrace();
        }
    }

    public String getStatusReport() {
        if (devices.isEmpty()) return "No devices in the system.";
        return devices.values().stream()
            .sorted(Comparator.comparingInt(IDevice::getId))
            .map(IDevice::getStatus)
            .collect(Collectors.joining(". ")) + ".";
    }

    public String getScheduledTasksReport() {
        if (schedules.isEmpty()) return "[]";
        return schedules.stream().map(Schedule::toString).collect(Collectors.joining(", ", "[", "]"));
    }

    public String getAutomatedTriggersReport() {
        if (triggers.isEmpty()) return "[]";
        return triggers.stream().map(Trigger::toString).collect(Collectors.joining(", ", "[", "]"));
    }
}

