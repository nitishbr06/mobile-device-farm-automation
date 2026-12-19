package com.mobilefarm.config;

public final class ExecutionTarget {

    public enum Type {
        LOCAL,
        BROWSERSTACK
    }

    private final Type type;
    private final DeviceConfig deviceConfig;
    private final String deviceName;
    private final String platformVersion;

    private ExecutionTarget(
            Type type,
            DeviceConfig deviceConfig,
            String deviceName,
            String platformVersion
    ) {
        this.type = type;
        this.deviceConfig = deviceConfig;
        this.deviceName = deviceName;
        this.platformVersion = platformVersion;
    }

    public static ExecutionTarget local(DeviceConfig deviceConfig) {
        if (deviceConfig == null) {
            throw new IllegalArgumentException(
                    "Local device configuration cannot be null."
            );
        }

        return new ExecutionTarget(
                Type.LOCAL,
                deviceConfig,
                deviceConfig.getDeviceName(),
                deviceConfig.getPlatformVersion()
        );
    }

    public static ExecutionTarget browserStack(
            String deviceName,
            String platformVersion
    ) {
        if (deviceName == null || deviceName.isBlank()) {
            throw new IllegalArgumentException(
                    "BrowserStack device name cannot be empty."
            );
        }

        if (platformVersion == null || platformVersion.isBlank()) {
            throw new IllegalArgumentException(
                    "BrowserStack platform version cannot be empty."
            );
        }

        return new ExecutionTarget(
                Type.BROWSERSTACK,
                null,
                deviceName.trim(),
                platformVersion.trim()
        );
    }

    public Type getType() {
        return type;
    }

    public DeviceConfig getDeviceConfig() {
        return deviceConfig;
    }

    public String getDeviceName() {
        return deviceName;
    }

    public String getPlatformVersion() {
        return platformVersion;
    }

    public boolean isLocal() {
        return type == Type.LOCAL;
    }

    public boolean isBrowserStack() {
        return type == Type.BROWSERSTACK;
    }
}