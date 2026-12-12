
package com.mobilefarm.config;

import java.util.ArrayList;
import java.util.List;

public final class DeviceConfigProvider {

    private DeviceConfigProvider() {
        // Prevent object creation
    }

    public static DeviceConfig getLocalDeviceConfig() {

        String deviceName = getEnvironmentVariable(
                "ANDROID_DEVICE_NAME",
                "Android Device"
        );

        String udid = getEnvironmentVariable(
                "ANDROID_UDID",
                null
        );

        String platformVersion = getEnvironmentVariable(
                "ANDROID_PLATFORM_VERSION",
                ""
        );

        String appiumServerUrl = getEnvironmentVariable(
                "APPIUM_SERVER_URL",
                "http://127.0.0.1:4723"
        );

        int systemPort = parseSystemPort(
                getEnvironmentVariable("ANDROID_SYSTEM_PORT", "8200")
        );

        return new DeviceConfig(
                deviceName,
                udid,
                platformVersion,
                appiumServerUrl,
                systemPort
        );
    }

    public static List<DeviceConfig> getLocalDeviceConfigs() {

        String[] deviceNames = getEnvironmentVariable(
                "ANDROID_DEVICE_NAMES",
                null
        ).split(",");

        String[] udids = getEnvironmentVariable(
                "ANDROID_UDIDS",
                null
        ).split(",");

        String[] systemPorts = getEnvironmentVariable(
                "ANDROID_SYSTEM_PORTS",
                null
        ).split(",");

        if (deviceNames.length != udids.length
                || deviceNames.length != systemPorts.length) {
            throw new IllegalArgumentException(
                    "Device names, UDIDs and system ports "
                            + "must contain the same number of entries."
            );
        }

        String platformVersion = getEnvironmentVariable(
                "ANDROID_PLATFORM_VERSION",
                ""
        );

        String appiumServerUrl = getEnvironmentVariable(
                "APPIUM_SERVER_URL",
                "http://127.0.0.1:4723"
        );

        List<DeviceConfig> devices = new ArrayList<>();

        for (int i = 0; i < deviceNames.length; i++) {

            DeviceConfig device = new DeviceConfig(
                    deviceNames[i].trim(),
                    udids[i].trim(),
                    platformVersion,
                    appiumServerUrl,
                    parseSystemPort(systemPorts[i].trim())
            );

            devices.add(device);
        }

        return devices;
    }

    private static int parseSystemPort(String value) {

        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                    "Android system port must be a valid integer: "
                            + value,
                    e
            );
        }
    }

    private static String getEnvironmentVariable(
            String variableName,
            String defaultValue
    ) {

        String value = System.getenv(variableName);

        if (value == null || value.isBlank()) {

            if (defaultValue == null) {
                throw new IllegalStateException(
                        "Required environment variable is missing: "
                                + variableName
                );
            }

            return defaultValue;
        }

        return value.trim();
    }
}
