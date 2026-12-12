package com.mobilefarm.tests;

import com.mobilefarm.config.DeviceConfig;
import com.mobilefarm.pages.HomePage;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.qameta.allure.Allure;

public class DeviceAwareHomePageTest extends BaseTest {

    @Test(
            dataProvider = "deviceConfigurations",
            dataProviderClass = DeviceDataProvider.class,
            description = "Verify home page on configured Android devices"
    )
    public void verifyHomePageOnConfiguredDevice(DeviceConfig deviceConfig) {

        Allure.parameter("Device Name", deviceConfig.getDeviceName());
        Allure.parameter("Device UDID", deviceConfig.getUdid());
        Allure.parameter("Platform", "Android");
        Allure.parameter(
                "Platform Version",
                String.valueOf(deviceConfig.getPlatformVersion())
        );
        HomePage homePage = new HomePage(driver.get());
        Assert.assertTrue(
                homePage.isHelloWorldDisplayed(),
                "Hello World should be displayed on "
                        + deviceConfig.getDeviceName()
        );

        Assert.assertEquals(
                homePage.getHelloWorldText(),
                "Hello World!"
        );

        System.out.println(
                "Home page validated successfully on: "
                        + deviceConfig.getDeviceName()
        );
    }
}