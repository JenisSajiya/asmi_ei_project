package com.smarthome.devices.factory;

import com.smarthome.devices.model.Device;
import com.smarthome.devices.model.DoorLock;
import com.smarthome.devices.model.Light;
import com.smarthome.devices.model.Thermostat;
import com.smarthome.util.LoggerUtil;
import java.util.Map;

public class DeviceFactory {
    public static Device createDevice(int id, String type, Map<String, String> properties) {
        // IMPROVEMENT: Converted to a modern rule switch.
        return switch (type.toLowerCase()) {
            case "light" -> new Light(id, properties.getOrDefault("status", "off"));
            case "thermostat" -> {
                int temp = Integer.parseInt(properties.getOrDefault("temperature", "70"));
                yield new Thermostat(id, temp);
            }
            case "door" -> new DoorLock(id, properties.getOrDefault("status", "locked"));
            default -> {
                LoggerUtil.log("Unknown device type: " + type);
                yield null;
            }
        };
    }
}
