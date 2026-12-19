package com.mobilefarm.tests;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

import com.mobilefarm.base.DriverFactory;
import com.mobilefarm.config.DeviceConfig;
import com.mobilefarm.config.ExecutionTarget;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.SkipException;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    protected ThreadLocal<AppiumDriver> driver = new ThreadLocal<>();
    @BeforeMethod(alwaysRun = true)
    public void setUp(Object[] parameters) {

        System.out.println("Starting mobile test execution...");

        ExecutionTarget executionTarget = null;
        DeviceConfig deviceConfig = null;

        if (parameters != null) {
            for (Object parameter : parameters) {

                if (parameter instanceof ExecutionTarget) {
                    executionTarget = (ExecutionTarget) parameter;
                    break;
                }

                if (parameter instanceof DeviceConfig) {
                    deviceConfig = (DeviceConfig) parameter;
                    break;
                }
            }
        }

        if (executionTarget != null) {

            if (executionTarget.isLocal()) {

                deviceConfig = executionTarget.getDeviceConfig();

                if (!isAndroidDeviceConnected(deviceConfig.getUdid())) {
                    throw new SkipException(
                            "Android device is not connected or ready: "
                                    + deviceConfig.getDeviceName()
                    );
                }
            }

            DriverFactory.initializeDriver(executionTarget);

        } else if (deviceConfig != null) {

            if (!isAndroidDeviceConnected(deviceConfig.getUdid())) {
                throw new SkipException(
                        "Android device is not connected or ready: "
                                + deviceConfig.getDeviceName()
                                + " | UDID: " + deviceConfig.getUdid()
                );
            }

            DriverFactory.initializeDriver(deviceConfig);

        } else {
            DriverFactory.initializeDriver();
        }

        driver.set(DriverFactory.getDriver());

        try {
            By compatibilityDialogOk = By.id("android:id/button1");

            new WebDriverWait(driver.get(), Duration.ofSeconds(5))
                    .until(ExpectedConditions.elementToBeClickable(
                            compatibilityDialogOk
                    ))
                    .click();

            System.out.println("Android compatibility dialog dismissed.");

        } catch (TimeoutException e) {
            System.out.println("No Android compatibility dialog displayed.");
        }

    }

    private boolean isAndroidDeviceConnected(String udid) {
        Process process = null;

        try {
            process = new ProcessBuilder(
                    "adb", "-s", udid, "get-state"
            ).redirectErrorStream(true).start();

            boolean completed = process.waitFor(
                    10, TimeUnit.SECONDS
            );

            if (!completed) {
                process.destroyForcibly();
                return false;
            }

            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(process.getInputStream()))) {

                String output = reader.readLine();

                return process.exitValue() == 0
                        && "device".equalsIgnoreCase(output);
            }

        } catch (Exception e) {
            return false;
        } finally {
            if (process != null && process.isAlive()) {
                process.destroyForcibly();
            }
        }
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {

        System.out.println("Closing mobile test session...");

        DriverFactory.quitDriver();
        driver.remove();

        System.out.println("Mobile test session closed.");
    }
}
