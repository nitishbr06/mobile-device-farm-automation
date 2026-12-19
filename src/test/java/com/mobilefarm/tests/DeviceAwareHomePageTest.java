package com.mobilefarm.tests;

import java.time.LocalTime;

import com.mobilefarm.config.ExecutionTarget;
import com.mobilefarm.pages.HomePage;

import io.qameta.allure.Allure;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DeviceAwareHomePageTest extends BaseTest {

    @Test(
            dataProvider = "executionTargets",
            dataProviderClass = DeviceDataProvider.class,
            description = "Verify home page on configured Android devices"
    )
    public void verifyHomePageOnConfiguredDevice(ExecutionTarget target) {

        System.out.println(
                "PARALLEL CHECK | Device: " + target.getDeviceName()
                        + " | Type: " + target.getType()
                        + " | Thread: " + Thread.currentThread().getName()
                        + " | Time: " + LocalTime.now()
        );

        Allure.parameter("Device Name", target.getDeviceName());
        Allure.parameter("Execution Type", target.getType());
        Allure.parameter("Platform", "Android");
        Allure.parameter(
                "Platform Version",
                String.valueOf(target.getPlatformVersion())
        );

        if (target.isLocal()) {
            Allure.parameter(
                    "Device UDID",
                    target.getDeviceConfig().getUdid()
            );
        }

        HomePage homePage = new HomePage(driver.get());

        Assert.assertTrue(
                homePage.isHelloWorldDisplayed(),
                "Hello World should be displayed on "
                        + target.getDeviceName()
        );

        Assert.assertEquals(
                homePage.getHelloWorldText(),
                "Hello World!"
        );

        System.out.println(
                "Home page validated successfully on: "
                        + target.getDeviceName()
        );
    }
}