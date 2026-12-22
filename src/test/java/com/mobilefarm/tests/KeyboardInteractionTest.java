
package com.mobilefarm.tests;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class KeyboardInteractionTest extends BaseTest {

    private static final By INPUT_FIELD =
            AppiumBy.accessibilityId("keyboard_test_input");

    private static final By SUBMIT_BUTTON =
            AppiumBy.androidUIAutomator(
                    "new UiSelector().text(\"SUBMIT TEXT\")"
            );

    private static final DateTimeFormatter TIMESTAMP_FORMAT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS");

    // Reusable timestamped device logger
    private void logStep(AndroidDriver driver, String message) {

        String timestamp = LocalDateTime.now()
                .format(TIMESTAMP_FORMAT);

        Object device = driver.getCapabilities()
                .getCapability("deviceName");

        String deviceName = device != null
                ? device.toString()
                : "Unknown Device";

        System.out.printf(
                "[%s] [DEVICE: %s] %s%n",
                timestamp,
                deviceName,
                message
        );
    }

    @Test(priority = 1)
    public void verifyKeyboardOpensOnInputFocus() {

        AndroidDriver driver = (AndroidDriver) this.driver.get();

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(10));

        logStep(driver, "========== KEYBOARD OPEN TEST ==========");
        logStep(driver, "Step 1: Locating keyboard input field.");

        WebElement input = wait.until(
                ExpectedConditions.elementToBeClickable(INPUT_FIELD));

        logStep(driver, "Step 2: Tapping input field.");
        input.click();

        logStep(driver, "Step 3: Checking keyboard visibility.");

        Assert.assertTrue(
                driver.isKeyboardShown(),
                "Keyboard did not appear after focusing input field."
        );

        logStep(driver, "RESULT: Keyboard opened successfully.");
    }

    @Test(priority = 2)
    public void verifyTextEntry() {

        AndroidDriver driver = (AndroidDriver) this.driver.get();

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(10));

        logStep(driver, "========== KEYBOARD TEXT ENTRY TEST ==========");
        logStep(driver, "Step 1: Locating input field.");

        WebElement input = wait.until(
                ExpectedConditions.elementToBeClickable(INPUT_FIELD));

        logStep(driver, "Step 2: Tapping input field to open keyboard.");
        input.click();

        String expectedText = "Mobile Farm Keyboard Test";

        logStep(driver, "Step 3: Entering test text.");
        input.sendKeys(expectedText);

        logStep(driver, "Step 4: Verifying entered text.");

        Assert.assertEquals(
                input.getText(),
                expectedText,
                "Entered text does not match expected text."
        );

        logStep(driver, "Step 5: Verifying keyboard remains visible.");

        Assert.assertTrue(
                driver.isKeyboardShown(),
                "Keyboard should remain visible after text entry."
        );

        logStep(driver, "RESULT: Text entry and keyboard visibility verified.");
    }

    @Test(priority = 8)
    public void verifyKeyboardDismissalOnSubmit() {

        AndroidDriver driver = (AndroidDriver) this.driver.get();

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(10));

        logStep(driver, "========== KEYBOARD DISMISSAL TEST ==========");
        logStep(driver, "Step 1: Locating input field.");

        WebElement input = wait.until(
                ExpectedConditions.elementToBeClickable(INPUT_FIELD));

        logStep(driver, "Step 2: Tapping input field.");
        input.click();

        String testText = "Dismiss Keyboard";

        logStep(driver, "Step 3: Entering test text.");
        input.sendKeys(testText);

        logStep(driver, "Step 4: Tapping SUBMIT TEXT button.");

        wait.until(
                ExpectedConditions.elementToBeClickable(SUBMIT_BUTTON)
        ).click();

        logStep(driver, "Step 5: Verifying keyboard is dismissed.");

        Assert.assertFalse(
                driver.isKeyboardShown(),
                "Keyboard should be dismissed after submitting text."
        );

        logStep(driver, "RESULT: Keyboard dismissed successfully.");
    }


    @Test(priority = 9)
    public void verifyBackButtonDismissesKeyboard() {

        AndroidDriver driver = (AndroidDriver) this.driver.get();

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(10));

        logStep(driver, "========== BACK BUTTON KEYBOARD TEST ==========");
        logStep(driver, "Step 1: Locating input field.");

        WebElement input = wait.until(
                ExpectedConditions.elementToBeClickable(INPUT_FIELD));

        logStep(driver, "Step 2: Tapping input field.");
        input.click();

        logStep(driver, "Step 3: Verifying keyboard is displayed.");

        Assert.assertTrue(
                driver.isKeyboardShown(),
                "Keyboard did not open."
        );

        logStep(driver, "Step 4: Pressing Android BACK button.");

        driver.pressKey(new KeyEvent(AndroidKey.BACK));

        logStep(driver, "Step 5: Verifying keyboard is dismissed.");

        Assert.assertFalse(
                driver.isKeyboardShown(),
                "Keyboard was not dismissed by Android BACK button."
        );

        logStep(driver, "RESULT: Android BACK button dismissed keyboard successfully.");
    }

    @Test(priority = 3)
    public void verifySpecialCharactersAndNumbers() {

        AndroidDriver driver = (AndroidDriver) this.driver.get();

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(10));

        logStep(driver, "========== SPECIAL CHARACTERS TEST ==========");
        logStep(driver, "Step 1: Locating input field.");

        WebElement input = wait.until(
                ExpectedConditions.elementToBeClickable(INPUT_FIELD));

        logStep(driver, "Step 2: Tapping input field.");
        input.click();

        String expectedText = "Mobile@123#Test!2026";

        logStep(driver, "Step 3: Entering text with numbers and special characters.");
        input.sendKeys(expectedText);

        logStep(driver, "Step 4: Verifying entered text.");

        Assert.assertEquals(
                input.getText(),
                expectedText,
                "Special characters or numbers were not entered correctly."
        );

        logStep(driver, "Step 5: Verifying keyboard remains visible.");

        Assert.assertTrue(
                driver.isKeyboardShown(),
                "Keyboard should remain visible after text entry."
        );

        logStep(driver, "RESULT: Numbers and special characters entered successfully.");
    }


    @Test(priority = 4)
    public void verifyLongTextInput() {

        AndroidDriver driver = (AndroidDriver) this.driver.get();

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(10));

        logStep(driver, "========== LONG TEXT INPUT TEST ==========");
        logStep(driver, "Step 1: Locating input field.");

        WebElement input = wait.until(
                ExpectedConditions.elementToBeClickable(INPUT_FIELD));

        logStep(driver, "Step 2: Tapping input field.");
        input.click();

        String expectedText =
                "Mobile Device Farm Automation Framework - "
                        + "Testing long text input on Android keyboard. "
                        + "Verifying that the complete text is entered "
                        + "without truncation or data loss. "
                        + "Appium automation validation.";

        logStep(driver, "Step 3: Entering long text. Characters: "
                + expectedText.length());

        input.sendKeys(expectedText);

        logStep(driver, "Step 4: Reading entered text.");

        String actualText = input.getText();

        logStep(driver, "Step 5: Comparing expected and actual text.");

        Assert.assertEquals(
                actualText,
                expectedText,
                "Long text was truncated or entered incorrectly."
        );

        logStep(driver, "Step 6: Verifying keyboard remains visible.");

        Assert.assertTrue(
                driver.isKeyboardShown(),
                "Keyboard should remain visible after long text entry."
        );

        logStep(driver, "RESULT: Long text entered and verified successfully. Characters: "
                + actualText.length());
    }

    @Test(priority = 5)
    public void verifySwitchingBetweenInputFields() {
        AndroidDriver driver = (AndroidDriver) this.driver.get();

        logStep(driver, "========== INPUT FIELD SWITCH TEST ==========");

        logStep(driver, "Step 1: Starting input field switching test");

        var firstInput = driver.findElement(
                AppiumBy.accessibilityId("keyboard_test_input"));

        var secondInput = driver.findElement(
                AppiumBy.accessibilityId("keyboard_test_input_second"));

        String firstText = "First field text";
        String secondText = "Second field text";

        firstInput.click();
        firstInput.sendKeys(firstText);

        Assert.assertEquals(firstInput.getText(), firstText,
                "First input field text mismatch");

        logStep(driver, "Step 2: First input field text entered successfully");

        secondInput.click();
        secondInput.sendKeys(secondText);

        Assert.assertEquals(secondInput.getText(), secondText,
                "Second input field text mismatch");

        Assert.assertTrue(driver.isKeyboardShown(),
                "Keyboard should remain visible after switching fields");

        Assert.assertEquals(firstInput.getText(), firstText,
                "First input field text should be retained");

        logStep(driver, "RESULT : Switched fields successfully; both values retained");
    }

    @Test(priority = 6)
    public void verifyKeyboardNextAction() {
        AndroidDriver driver = (AndroidDriver) this.driver.get();

        logStep(driver, "========== KEYBOARD NEXT ACTION TEST ==========");
        logStep(driver, "Step 1: Starting keyboard NEXT action test");

        var firstInput = driver.findElement(
                AppiumBy.accessibilityId("keyboard_test_input"));

        var secondInput = driver.findElement(
                AppiumBy.accessibilityId("keyboard_test_input_second"));

        firstInput.click();

        Assert.assertTrue(driver.isKeyboardShown(),
                "Keyboard should be visible");

        driver.executeScript("mobile: performEditorAction",
                java.util.Map.of("action", "next"));

        Assert.assertTrue(secondInput.getAttribute("focused").equals("true"),
                "NEXT action should focus the second input field");

        logStep(driver, "RESULT : NEXT action successfully focused the second input");
    }

    @Test(priority = 7)
    public void verifyKeyboardDoneAction() {
        AndroidDriver driver = (AndroidDriver) this.driver.get();

        logStep(driver, "========== KEYBOARD DONE ACTION TEST ==========");
        logStep(driver, "Step 1: Starting keyboard DONE action test");

        var secondInput = driver.findElement(
                AppiumBy.accessibilityId("keyboard_test_input_second"));

        secondInput.click();

        Assert.assertTrue(driver.isKeyboardShown(),
                "Keyboard should be visible before DONE action");

        driver.executeScript("mobile: performEditorAction",
                java.util.Map.of("action", "done"));

        Assert.assertFalse(driver.isKeyboardShown(),
                "DONE action should dismiss the keyboard");

        logStep(driver, "RESULT : DONE action successfully dismissed the keyboard");
    }

}
