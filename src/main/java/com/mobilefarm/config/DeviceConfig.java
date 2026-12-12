package com.mobilefarm.config;

public class DeviceConfig {

    private final String deviceName;
    private final String udid;
    private final String platformVersion;
    private final String appiumServerUrl;
    private final int systemPort;

    public DeviceConfig(
            String deviceName,
            String udid,
            String platformVersion,
            String appiumServerUrl,
            int systemPort
    ) {
        if (deviceName == null || deviceName.isBlank()) {
            throw new IllegalArgumentException("Device name cannot be empty.");
        }

        if (udid == null || udid.isBlank()) {
            throw new IllegalArgumentException("Device UDID cannot be empty.");
        }

        if (appiumServerUrl == null || appiumServerUrl.isBlank()) {
            throw new IllegalArgumentException("Appium server URL cannot be empty.");
        }

        if (systemPort < 1 || systemPort > 65535) {
            throw new IllegalArgumentException("Invalid UiAutomator2 system port.");
        }

        this.deviceName = deviceName;
        this.udid = udid;
        this.platformVersion = platformVersion;
        this.appiumServerUrl = appiumServerUrl;
        this.systemPort = systemPort;
    }

    public String getDeviceName() {
        return deviceName;
    }

    public String getUdid() {
        return udid;
    }

    public String getPlatformVersion() {
        return platformVersion;
    }

    public String getAppiumServerUrl() {
        return appiumServerUrl;
    }

    public int getSystemPort() {
        return systemPort;
    }
}