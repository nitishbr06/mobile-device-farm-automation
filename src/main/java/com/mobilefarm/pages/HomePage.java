
package com.mobilefarm.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {

    private final AppiumDriver driver;
    private final WebDriverWait wait;

    private final By helloWorldText = AppiumBy.id(
        "com.browserstack.browserstack_android_sample_app:id/HelloWorldTextView"
    );

    private final By toolbar = AppiumBy.id(
        "com.browserstack.browserstack_android_sample_app:id/toolbar"
    );

    private final By floatingActionButton = AppiumBy.id(
        "com.browserstack.browserstack_android_sample_app:id/fab"
    );

    private final By snackbarMessage = By.xpath(
        "//*[@text='Replace with your own action']"
    );

    public HomePage(AppiumDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(
            driver,
            Duration.ofSeconds(10)
        );
    }

    public boolean isHelloWorldDisplayed() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(helloWorldText)
        ).isDisplayed();
    }

    public String getHelloWorldText() {
        WebElement element = wait.until(
            ExpectedConditions.visibilityOfElementLocated(helloWorldText)
        );

        return element.getText();
    }

    public boolean isToolbarDisplayed() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(toolbar)
        ).isDisplayed();
    }

    public void tapFloatingActionButton() {
        wait.until(
            ExpectedConditions.elementToBeClickable(floatingActionButton)
        ).click();
    }

    public boolean isSnackbarDisplayed() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(snackbarMessage)
        ).isDisplayed();
    }
    public String getSnackbarMessage() {
        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(snackbarMessage)
        );

        return element.getText();
    }
}
