
package com.mobilefarm.base;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

import com.mobilefarm.config.DeviceConfig;
import com.mobilefarm.config.DeviceConfigProvider;
import com.mobilefarm.config.ExecutionTarget;

public final class DriverFactory {

    private static final ThreadLocal<AppiumDriver> DRIVER =
            new ThreadLocal<>();

    private static final String APP_PROFILE = System.getenv()
            .getOrDefault("APP_PROFILE", "sample");

    private static boolean isPermissionProfile() {
        return "permissions".equalsIgnoreCase(APP_PROFILE);
    }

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
    public static void initializeDriver(DeviceConfig deviceConfig) {

        String mode = System.getProperty(
                "execution.mode",
                System.getenv().getOrDefault("EXECUTION_MODE", "local")
        );

        if (!"local".equalsIgnoreCase(mode)) {
            throw new IllegalStateException(
                    "Explicit DeviceConfig is currently supported only "
                            + "for local execution."
            );
        }

        initializeLocalDriver(deviceConfig);
    }
    public static void initializeDriver(ExecutionTarget target) {

        if (target == null) {
            throw new IllegalArgumentException(
                    "Execution target cannot be null."
            );
        }

        if (DRIVER.get() != null) {
            throw new IllegalStateException(
                    "Driver already initialized for this thread."
            );
        }

        if (target.isLocal()) {

            initializeLocalDriver(target.getDeviceConfig());

        } else if (target.isBrowserStack()) {

            initializeBrowserStackDriver(
                    target.getDeviceName(),
                    target.getPlatformVersion()
            );

        } else {

            throw new IllegalArgumentException(
                    "Unsupported execution target: " + target.getType()
            );
        }
    }

    private static void initializeLocalDriver() {

        java.util.List<DeviceConfig> devices =
                DeviceConfigProvider.getLocalDeviceConfigs();

        if (devices == null || devices.isEmpty()) {
            throw new IllegalStateException(
                    "No local Android device configurations found."
            );
        }

        // Use the first configured local device for standard local tests.
        initializeLocalDriver(devices.get(0));
    }

    public static void initializeLocalDriver(DeviceConfig deviceConfig) {

        if (deviceConfig == null) {
            throw new IllegalArgumentException(
                    "Device configuration cannot be null."
            );
        }

        if (DRIVER.get() != null) {
            throw new IllegalStateException(
                    "Driver already initialized for this thread."
            );
        }

        String appPath = isPermissionProfile()
                ? java.nio.file.Paths.get("apps/permission-test-app-debug.apk")
                .toAbsolutePath()
                .normalize()
                .toString()
                : System.getenv("APP_PATH");
        if (appPath == null || appPath.isBlank()) {
            throw new IllegalStateException(
                    "APP_PATH environment variable is required."
            );
        }

        UiAutomator2Options options = new UiAutomator2Options();

        options.setPlatformName("Android");
        options.setAutomationName("UiAutomator2");

        options.setDeviceName(deviceConfig.getDeviceName());
        options.setUdid(deviceConfig.getUdid());

        if (!deviceConfig.getPlatformVersion().isBlank()) {
            options.setPlatformVersion(deviceConfig.getPlatformVersion());
        }

        String appPackage = isPermissionProfile()
                ? "com.mobilefarm.permissiontest"
                : "com.browserstack.browserstack_android_sample_app";

        String appActivity = isPermissionProfile()
                ? "com.mobilefarm.permissiontest.MainActivity"
                : "com.browserstack.browserstack_android_sample_app.MainActivity";

        options.setAppPackage(appPackage);
        options.setAppActivity(appActivity);

        options.setCapability(
                "appium:appWaitActivity",
                appActivity
        );

        options.setCapability("appium:appWaitDuration", 60000);
        options.setCapability(
                "appium:autoGrantPermissions",
                !isPermissionProfile()
        );        options.setCapability("appium:noReset", false);
        options.setCapability("appium:appWaitForLaunch", true);

        options.setCapability(
                "appium:systemPort",
                deviceConfig.getSystemPort()
        );

        options.setApp(appPath);
        options.setNewCommandTimeout(
                java.time.Duration.ofSeconds(120)
        );

        try {

            AndroidDriver androidDriver = new AndroidDriver(
                    new URL(deviceConfig.getAppiumServerUrl()),
                    options
            );

            DRIVER.set(androidDriver);

            System.out.println(
                    "Local Android session started successfully on: "
                            + deviceConfig.getDeviceName()
            );

        } catch (MalformedURLException e) {

            throw new RuntimeException(
                    "Invalid local Appium server URL: "
                            + deviceConfig.getAppiumServerUrl(),
                    e
            );

        } catch (Exception e) {

            DRIVER.remove();

            throw new RuntimeException(
                    "Failed to initialize local Appium session on: "
                            + deviceConfig.getDeviceName(),
                    e
            );

        }
    }


    private static void initializeBrowserStackDriver(
            String deviceName,
            String osVersion
    ) {

        String username = requireEnvironmentVariable(
                "BROWSERSTACK_USERNAME"
        );

        String accessKey = requireEnvironmentVariable(
                "BROWSERSTACK_ACCESS_KEY"
        );

        String appId = requireEnvironmentVariable(
                "BROWSERSTACK_APP_ID"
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

            AndroidDriver androidDriver = new AndroidDriver(hubUrl, options);
            DRIVER.set(androidDriver);

            System.out.println(
                    "BrowserStack Android session started successfully."
            );

        } catch (Exception e) {
            DRIVER.remove();

            throw new RuntimeException(
                    "Failed to initialize BrowserStack session on: " + deviceName,
                    e
            );
        }

    }
    private static void initializeBrowserStackDriver() {

        String deviceName = System.getenv().getOrDefault(
                "BS_DEVICE_NAME", "Google Pixel 8"
        );

        String osVersion = System.getenv().getOrDefault(
                "BS_OS_VERSION", "14.0"
        );

        initializeBrowserStackDriver(deviceName, osVersion);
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
