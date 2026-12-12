
package com.mobilefarm.tests;

import com.mobilefarm.base.DriverFactory;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

public class BaseTest {

    protected AppiumDriver driver;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {

        System.out.println("Starting mobile test execution...");

        DriverFactory.initializeDriver();
        driver = DriverFactory.getDriver();

        System.out.println("Appium driver initialized.");

        // Dismiss Android compatibility warning if displayed.
        try {
            By compatibilityDialogOk = By.id("android:id/button1");

            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.elementToBeClickable(
                            compatibilityDialogOk
                    ))
                    .click();

            System.out.println("Android compatibility dialog dismissed.");

        } catch (TimeoutException e) {
            System.out.println("No Android compatibility dialog displayed.");
        }
    }
    @AfterMethod(alwaysRun = true)
    public void tearDown() {

        System.out.println("Closing mobile test session...");

        DriverFactory.quitDriver();

        System.out.println("Mobile test session closed.");
    }
}
