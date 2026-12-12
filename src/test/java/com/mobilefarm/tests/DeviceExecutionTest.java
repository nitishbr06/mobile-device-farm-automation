package com.mobilefarm.tests;

import com.mobilefarm.base.DriverFactory;
import com.mobilefarm.config.DeviceConfig;

import io.appium.java_client.AppiumDriver;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.SkipException;

public class DeviceExecutionTest {

    @Test(
            dataProvider = "deviceConfigurations",
            dataProviderClass = DeviceDataProvider.class,
            description = "Verify device-specific Appium initialization"
    )
    public void verifyDeviceSpecificExecution(DeviceConfig deviceConfig) {

        // Only execute against the verified physical device for now.
        if (!"R9ZY70GE8CN".equals(deviceConfig.getUdid())) {
            throw new SkipException(
                    "Device is not connected or verified: "
                            + deviceConfig.getDeviceName()
            );
        }

        try {
            DriverFactory.initializeDriver(deviceConfig);

            AppiumDriver driver = DriverFactory.getDriver();

            Assert.assertNotNull(
                    driver,
                    "Appium driver should be initialized."
            );

            Assert.assertNotNull(
                    driver.getSessionId(),
                    "Appium session should have a valid session ID."
            );

            System.out.println(
                    "Device-specific execution successful: "
                            + deviceConfig.getDeviceName()
            );

        } finally {
            DriverFactory.quitDriver();
        }
    }
}