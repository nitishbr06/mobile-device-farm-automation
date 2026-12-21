
package com.mobilefarm.config;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public final class DeviceConfigProvider {

    private DeviceConfigProvider() {
        // Prevent object creation
    }

    public static DeviceConfig getLocalDeviceConfig() {

        String deviceName = getEnvironmentVariable(
                "ANDROID_DEVICE_NAME", "Android Device"
        );

        String udid = getEnvironmentVariable(
                "ANDROID_UDID", null
        );

        String platformVersion = getEnvironmentVariable(
                "ANDROID_PLATFORM_VERSION", ""
        );

        String appiumServerUrl = getEnvironmentVariable(
                "APPIUM_SERVER_URL", "http://127.0.0.1:4723"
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
                "ANDROID_DEVICE_NAMES", null
        ).split(",");

        String[] udids = getEnvironmentVariable(
                "ANDROID_UDIDS", null
        ).split(",");

        String[] systemPorts = getEnvironmentVariable(
                "ANDROID_SYSTEM_PORTS", null
        ).split(",");

        if (deviceNames.length != udids.length
                || deviceNames.length != systemPorts.length) {
            throw new IllegalArgumentException(
                    "Device names, UDIDs and system ports "
                            + "must contain the same number of entries."
            );
        }

        String platformVersion = getEnvironmentVariable(
                "ANDROID_PLATFORM_VERSION", ""
        );

        String appiumServerUrl = getEnvironmentVariable(
                "APPIUM_SERVER_URL", "http://127.0.0.1:4723"
        );

        List<DeviceConfig> devices = new ArrayList<>();

        for (int i = 0; i < deviceNames.length; i++) {

            String deviceName = deviceNames[i].trim();
            String udid = udids[i].trim();
            int systemPort = parseSystemPort(systemPorts[i].trim());

            devices.add(new DeviceConfig(
                    deviceName,
                    udid,
                    platformVersion,
                    appiumServerUrl,
                    systemPort
            ));
        }
        validateUniqueConfigurations(devices);

        return devices;
    }

    public static List<ExecutionTarget> getExecutionTargets() {

        List<ExecutionTarget> targets = new ArrayList<>();

        // Add configured local Android devices.
        for (DeviceConfig device : getLocalDeviceConfigs()) {
            targets.add(ExecutionTarget.local(device));
        }

        // Add BrowserStack targets when credentials and app ID are configured.
        String username = System.getenv("BROWSERSTACK_USERNAME");
        String accessKey = System.getenv("BROWSERSTACK_ACCESS_KEY");
        String appId = System.getenv("BROWSERSTACK_APP_ID");

        if (isConfigured(username)
                && isConfigured(accessKey)
                && isConfigured(appId)) {

            String[] deviceNames = getEnvironmentVariable(
                    "BS_DEVICE_NAMES",
                    getEnvironmentVariable("BS_DEVICE_NAME", "Google Pixel 8")
            ).split(",");

            String[] platformVersions = getEnvironmentVariable(
                    "BS_OS_VERSIONS",
                    getEnvironmentVariable("BS_OS_VERSION", "14.0")
            ).split(",");

            if (deviceNames.length != platformVersions.length) {
                throw new IllegalArgumentException(
                        "BrowserStack device names and OS versions must have matching counts."
                );
            }

            for (int i = 0; i < deviceNames.length; i++) {

                String deviceName = deviceNames[i].trim();
                String platformVersion = platformVersions[i].trim();

                if (!isConfigured(deviceName)
                        || !isConfigured(platformVersion)) {
                    throw new IllegalArgumentException(
                            "BrowserStack device names and OS versions cannot be empty."
                    );
                }

                targets.add(ExecutionTarget.browserStack(
                        deviceName, platformVersion
                ));

                System.out.println(
                        "BrowserStack target added: "
                                + deviceName + " / Android " + platformVersion
                );
            }

        } else {
            System.out.println(
                    "BrowserStack execution skipped: credentials or app ID not configured."
            );
        }

        validateUniqueExecutionTargets(targets);

        return targets;
    }

    public static void validateUniqueExecutionTargets(
            List<ExecutionTarget> targets
    ) {

        if (targets == null || targets.isEmpty()) {
            throw new IllegalArgumentException(
                    "At least one execution target is required."
            );
        }

        Set<String> uniqueTargets = new HashSet<>();

        for (ExecutionTarget target : targets) {

            if (target == null) {
                throw new IllegalArgumentException(
                        "Execution target cannot be null."
                );
            }

            if (target.isBrowserStack()) {

                String key = target.getDeviceName().trim().toLowerCase()
                        + "|" + target.getPlatformVersion().trim();

                if (!uniqueTargets.add(key)) {
                    throw new IllegalArgumentException(
                            "Duplicate BrowserStack device/OS combination: "
                                    + target.getDeviceName()
                                    + " / Android "
                                    + target.getPlatformVersion()
                    );
                }
            }
        }
    }

    private static boolean isConfigured(String value) {
        return value != null && !value.isBlank();
    }

    public static void validateUniqueConfigurations(List<DeviceConfig> devices) {

        if (devices == null || devices.isEmpty()) {
            throw new IllegalArgumentException(
                    "At least one local device configuration is required."
            );
        }
        Set<String> uniqueUdids = new HashSet<>();
        Set<Integer> uniqueSystemPorts = new HashSet<>();

        for (DeviceConfig device : devices) {

            if (!uniqueUdids.add(device.getUdid())) {
                throw new IllegalArgumentException(
                        "Duplicate Android device UDID found: "
                                + device.getUdid()
                );
            }

            if (!uniqueSystemPorts.add(device.getSystemPort())) {
                throw new IllegalArgumentException(
                        "Duplicate UiAutomator2 system port found: "
                                + device.getSystemPort()
                );
            }
        }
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
