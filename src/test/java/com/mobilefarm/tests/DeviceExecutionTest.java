
package com.mobilefarm.tests;

import com.mobilefarm.base.DriverFactory;
import com.mobilefarm.config.ExecutionTarget;

import io.appium.java_client.AppiumDriver;

import org.testng.Assert;
import org.testng.annotations.Test;

public class DeviceExecutionTest {

    @Test(
            dataProvider = "executionTargets",
            dataProviderClass = DeviceDataProvider.class,
            description = "Verify Appium initialization on configured execution targets"
    )
    public void verifyDeviceSpecificExecution(ExecutionTarget target) {

        try {
            DriverFactory.initializeDriver(target);

            AppiumDriver driver = DriverFactory.getDriver();

            Assert.assertNotNull(
                    driver,
                    "Appium driver should be initialized on "
                            + target.getDeviceName()
            );

            Assert.assertNotNull(
                    driver.getSessionId(),
                    "Appium session should have a valid session ID on "
                            + target.getDeviceName()
            );

            System.out.println(
                    "Device-specific execution successful: "
                            + target.getDeviceName()
                            + " | Type: " + target.getType()
            );

        } finally {
            DriverFactory.quitDriver();
        }
    }
}
