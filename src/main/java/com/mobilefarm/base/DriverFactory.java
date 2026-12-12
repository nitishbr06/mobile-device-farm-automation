
package com.mobilefarm.base;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

public final class DriverFactory {

    private static final ThreadLocal<AppiumDriver> DRIVER =
            new ThreadLocal<>();

    private DriverFactory() {
        // Prevent object creation
    }

    public static AppiumDriver getDriver() {
        return DRIVER.get();
    }

    public static void initializeDriver() {

        String mode = System.getProperty(
                "execution.mode",
                System.getenv().getOrDefault("EXECUTION_MODE", "local")
        );

        if (DRIVER.get() != null) {
            throw new IllegalStateException(
                    "Driver already initialized for this thread."
            );
        }

        if ("browserstack".equalsIgnoreCase(mode)) {
            initializeBrowserStackDriver();
        } else if ("local".equalsIgnoreCase(mode)) {
            initializeLocalDriver();
        } else {
            throw new IllegalArgumentException(
                    "Unsupported execution mode: " + mode
            );
        }
    }

    private static void initializeLocalDriver() {

        String serverUrl = System.getenv().getOrDefault(
                "APPIUM_SERVER_URL",
                "http://127.0.0.1:4723"
        );

        String deviceName = System.getenv().getOrDefault(
                "ANDROID_DEVICE_NAME",
                "Android Device"
        );

        String appPath = System.getenv("APP_PATH");

        if (appPath == null || appPath.isBlank()) {
            throw new IllegalStateException(
                    "APP_PATH environment variable is required."
            );
        }

        UiAutomator2Options options = new UiAutomator2Options();

        options.setPlatformName("Android");
        options.setAutomationName("UiAutomator2");
        options.setDeviceName(deviceName);
        options.setAppPackage(
                "com.browserstack.browserstack_android_sample_app"
        );

        options.setAppActivity(
                "com.browserstack.browserstack_android_sample_app.MainActivity"
        );

        options.setCapability("appium:appWaitActivity",
                "com.browserstack.browserstack_android_sample_app.MainActivity");

        options.setCapability("appium:appWaitDuration", 60000);

        options.setCapability("appium:autoGrantPermissions", true);
        options.setCapability("appium:noReset", false);
        options.setCapability("appium:appWaitForLaunch", true);
        options.setApp(appPath);
        options.setNewCommandTimeout(java.time.Duration.ofSeconds(120));

        String udid = System.getenv("ANDROID_UDID");

        if (udid != null && !udid.isBlank()) {
            options.setUdid(udid);
        }

        try {
            DRIVER.set(
                    new AndroidDriver(new URL(serverUrl), options)
            );

            System.out.println(
                    "Local Android session started successfully."
            );

        } catch (MalformedURLException e) {
            throw new RuntimeException(
                    "Invalid local Appium server URL: " + serverUrl, e
            );
        }
    }

    private static void initializeBrowserStackDriver() {

        String username = requireEnvironmentVariable(
                "BROWSERSTACK_USERNAME"
        );

        String accessKey = requireEnvironmentVariable(
                "BROWSERSTACK_ACCESS_KEY"
        );

        String appId = requireEnvironmentVariable(
                "BROWSERSTACK_APP_ID"
        );

        String deviceName = System.getenv().getOrDefault(
                "BS_DEVICE_NAME",
                "Google Pixel 8"
        );

        String osVersion = System.getenv().getOrDefault(
                "BS_OS_VERSION",
                "14.0"
        );

        UiAutomator2Options options = new UiAutomator2Options();

        options.setPlatformName("Android");
        options.setAutomationName("UiAutomator2");
        options.setDeviceName(deviceName);
        options.setPlatformVersion(osVersion);
        options.setApp(appId);

        Map<String, Object> browserStackOptions = new HashMap<>();

        browserStackOptions.put("projectName",
                "Mobile Device Farm Automation");

        browserStackOptions.put("buildName",
                "Mobile Automation Build");

        browserStackOptions.put("sessionName",
                Thread.currentThread().getName());

        browserStackOptions.put("debug", true);
        browserStackOptions.put("networkLogs", true);

        options.setCapability(
                "bstack:options",
                browserStackOptions
        );

        try {
            URL hubUrl = new URL(
                    "https://" + username + ":" + accessKey
                            + "@hub-cloud.browserstack.com/wd/hub"
            );

            DRIVER.set(new AndroidDriver(hubUrl, options));

            System.out.println(
                    "BrowserStack Android session started successfully."
            );

        } catch (MalformedURLException e) {
            throw new RuntimeException(
                    "Invalid BrowserStack hub URL.", e
            );
        }
    }

    private static String requireEnvironmentVariable(String name) {

        String value = System.getenv(name);

        if (value == null || value.isBlank()) {
            throw new IllegalStateException(
                    "Missing required environment variable: " + name
            );
        }

        return value;
    }

    public static void quitDriver() {

        AppiumDriver driver = DRIVER.get();

        if (driver != null) {
            try {
                driver.quit();
                System.out.println("Appium session closed.");
            } finally {
                DRIVER.remove();
            }
        }
    }
}
