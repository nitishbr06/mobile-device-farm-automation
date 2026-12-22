
package com.mobilefarm.tests;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class RuntimePermissionTest extends BaseTest {

    @Test
    public void verifyCameraPermissionRequest() {
        AppiumDriver appiumDriver = driver.get();

        Assert.assertNotNull(
                appiumDriver,
                "Appium driver was not initialized."
        );

        By cameraButton = By.xpath(
                "//*[@text='REQUEST CAMERA PERMISSION']"
        );

        new WebDriverWait(appiumDriver, Duration.ofSeconds(15))
                .until(ExpectedConditions.elementToBeClickable(cameraButton))
                .click();

        By permissionDialog = By.id(
                "com.android.permissioncontroller:id/permission_message"
        );

        Assert.assertTrue(
                new WebDriverWait(appiumDriver, Duration.ofSeconds(10))
                        .until(ExpectedConditions.visibilityOfElementLocated(
                                permissionDialog
                        )).isDisplayed(),
                "Camera permission dialog was not displayed."
        );

        System.out.println(
                "Camera runtime permission dialog displayed successfully."
        );
        By allowButton = By.id(
                "com.android.permissioncontroller:id/permission_allow_foreground_only_button"
        );

        new WebDriverWait(appiumDriver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(allowButton))
                .click();

        new WebDriverWait(appiumDriver, Duration.ofSeconds(10))
                .until(ExpectedConditions.invisibilityOfElementLocated(permissionDialog));

        System.out.println("Camera permission granted successfully.");
        assertPermissionGranted("android.permission.CAMERA");
    }

    @Test
    public void verifyMicrophonePermissionRequest() {
        AppiumDriver appiumDriver = driver.get();

        By microphoneButton = By.xpath(
                "//*[@text='REQUEST MICROPHONE PERMISSION']"
        );

        new WebDriverWait(appiumDriver, Duration.ofSeconds(15))
                .until(ExpectedConditions.elementToBeClickable(microphoneButton))
                .click();

        By permissionDialog = By.id(
                "com.android.permissioncontroller:id/permission_message"
        );

        Assert.assertTrue(
                new WebDriverWait(appiumDriver, Duration.ofSeconds(10))
                        .until(ExpectedConditions.visibilityOfElementLocated(
                                permissionDialog
                        )).isDisplayed(),
                "Microphone permission dialog was not displayed."
        );

        System.out.println("Microphone runtime permission dialog displayed successfully.");

        By allowButton = By.id(
                "com.android.permissioncontroller:id/permission_allow_foreground_only_button"
        );

        new WebDriverWait(appiumDriver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(allowButton))
                .click();

        new WebDriverWait(appiumDriver, Duration.ofSeconds(10))
                .until(ExpectedConditions.invisibilityOfElementLocated(permissionDialog));

        System.out.println("Microphone permission granted successfully.");
        assertPermissionGranted("android.permission.RECORD_AUDIO");
    }

    @Test
    public void verifyMicrophonePermissionDenial() {
        AppiumDriver appiumDriver = driver.get();

        Assert.assertNotNull(
                appiumDriver,
                "Appium driver was not initialized."
        );

        By microphoneButton = By.xpath(
                "//*[@text='REQUEST MICROPHONE PERMISSION']"
        );

        new WebDriverWait(appiumDriver, Duration.ofSeconds(15))
                .until(ExpectedConditions.elementToBeClickable(microphoneButton))
                .click();

        By permissionDialog = By.id(
                "com.android.permissioncontroller:id/permission_message"
        );

        new WebDriverWait(appiumDriver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(permissionDialog));

        By denyButton = By.id(
                "com.android.permissioncontroller:id/permission_deny_button"
        );

        new WebDriverWait(appiumDriver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(denyButton))
                .click();

        new WebDriverWait(appiumDriver, Duration.ofSeconds(10))
                .until(ExpectedConditions.invisibilityOfElementLocated(permissionDialog));

        assertPermissionDenied("android.permission.RECORD_AUDIO");

        System.out.println("Microphone permission denial verified successfully.");
    }


    @Test
    public void verifyLocationPermissionRequest() {
        AppiumDriver appiumDriver = driver.get();

        By locationButton = By.xpath(
                "//*[@text='REQUEST LOCATION PERMISSION']"
        );

        new WebDriverWait(appiumDriver, Duration.ofSeconds(15))
                .until(ExpectedConditions.elementToBeClickable(locationButton))
                .click();

        By permissionDialog = By.id(
                "com.android.permissioncontroller:id/permission_message"
        );

        Assert.assertTrue(
                new WebDriverWait(appiumDriver, Duration.ofSeconds(10))
                        .until(ExpectedConditions.visibilityOfElementLocated(
                                permissionDialog
                        )).isDisplayed(),
                "Location permission dialog was not displayed."
        );

        System.out.println("Location runtime permission dialog displayed successfully.");

        By allowButton = By.id(
                "com.android.permissioncontroller:id/permission_allow_foreground_only_button"
        );

        new WebDriverWait(appiumDriver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(allowButton))
                .click();

        new WebDriverWait(appiumDriver, Duration.ofSeconds(10))
                .until(ExpectedConditions.invisibilityOfElementLocated(permissionDialog));

        System.out.println("Location permission granted successfully.");
        assertPermissionGranted("android.permission.ACCESS_FINE_LOCATION");
    }
    @Test
    public void verifyCameraPermissionDenial() {
        AppiumDriver appiumDriver = driver.get();

        Assert.assertNotNull(
                appiumDriver,
                "Appium driver was not initialized."
        );

        By cameraButton = By.xpath(
                "//*[@text='REQUEST CAMERA PERMISSION']"
        );

        new WebDriverWait(appiumDriver, Duration.ofSeconds(15))
                .until(ExpectedConditions.elementToBeClickable(cameraButton))
                .click();

        By permissionDialog = By.id(
                "com.android.permissioncontroller:id/permission_message"
        );

        new WebDriverWait(appiumDriver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(permissionDialog));

        By denyButton = By.id(
                "com.android.permissioncontroller:id/permission_deny_button"
        );

        new WebDriverWait(appiumDriver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(denyButton))
                .click();

        new WebDriverWait(appiumDriver, Duration.ofSeconds(10))
                .until(ExpectedConditions.invisibilityOfElementLocated(permissionDialog));

        assertPermissionDenied("android.permission.CAMERA");

        System.out.println("Camera permission denial verified successfully.");
    }

    @Test
    public void verifyLocationPermissionDenial() {
        AppiumDriver appiumDriver = driver.get();

        Assert.assertNotNull(
                appiumDriver,
                "Appium driver was not initialized."
        );

        By locationButton = By.xpath(
                "//*[@text='REQUEST LOCATION PERMISSION']"
        );

        new WebDriverWait(appiumDriver, Duration.ofSeconds(15))
                .until(ExpectedConditions.elementToBeClickable(locationButton))
                .click();

        By permissionDialog = By.id(
                "com.android.permissioncontroller:id/permission_message"
        );

        new WebDriverWait(appiumDriver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(permissionDialog));

        By denyButton = By.id(
                "com.android.permissioncontroller:id/permission_deny_button"
        );

        new WebDriverWait(appiumDriver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(denyButton))
                .click();

        new WebDriverWait(appiumDriver, Duration.ofSeconds(10))
                .until(ExpectedConditions.invisibilityOfElementLocated(permissionDialog));

        assertPermissionDenied("android.permission.ACCESS_FINE_LOCATION");

        System.out.println("Location permission denial verified successfully.");
    }

    @Test
    public void verifyCameraPermissionRecovery() {
        AppiumDriver appiumDriver = driver.get();

        Assert.assertNotNull(
                appiumDriver,
                "Appium driver was not initialized."
        );

        By cameraButton = By.xpath(
                "//*[@text='REQUEST CAMERA PERMISSION']"
        );

        new WebDriverWait(appiumDriver, Duration.ofSeconds(15))
                .until(ExpectedConditions.elementToBeClickable(cameraButton))
                .click();

        By permissionDialog = By.id(
                "com.android.permissioncontroller:id/permission_message"
        );

        new WebDriverWait(appiumDriver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(permissionDialog));

        By allowButton = By.id(
                "com.android.permissioncontroller:id/permission_allow_foreground_only_button"
        );

        new WebDriverWait(appiumDriver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(allowButton))
                .click();

        new WebDriverWait(appiumDriver, Duration.ofSeconds(10))
                .until(ExpectedConditions.invisibilityOfElementLocated(permissionDialog));

        assertPermissionGranted("android.permission.CAMERA");

        System.out.println("Camera permission recovery verified successfully.");
    }

    @Test
    public void verifyMicrophonePermissionRecovery() {
        AppiumDriver appiumDriver = driver.get();

        Assert.assertNotNull(
                appiumDriver,
                "Appium driver was not initialized."
        );

        By microphoneButton = By.xpath(
                "//*[@text='REQUEST MICROPHONE PERMISSION']"
        );

        new WebDriverWait(appiumDriver, Duration.ofSeconds(15))
                .until(ExpectedConditions.elementToBeClickable(microphoneButton))
                .click();

        By permissionDialog = By.id(
                "com.android.permissioncontroller:id/permission_message"
        );

        new WebDriverWait(appiumDriver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(permissionDialog));

        By allowButton = By.id(
                "com.android.permissioncontroller:id/permission_allow_foreground_only_button"
        );

        new WebDriverWait(appiumDriver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(allowButton))
                .click();

        new WebDriverWait(appiumDriver, Duration.ofSeconds(10))
                .until(ExpectedConditions.invisibilityOfElementLocated(permissionDialog));

        assertPermissionGranted("android.permission.RECORD_AUDIO");

        System.out.println("Microphone permission recovery verified successfully.");
    }

    @Test
    public void verifyLocationPermissionRecovery() {
        AppiumDriver appiumDriver = driver.get();

        Assert.assertNotNull(
                appiumDriver,
                "Appium driver was not initialized."
        );

        By locationButton = By.xpath(
                "//*[@text='REQUEST LOCATION PERMISSION']"
        );

        new WebDriverWait(appiumDriver, Duration.ofSeconds(15))
                .until(ExpectedConditions.elementToBeClickable(locationButton))
                .click();

        By permissionDialog = By.id(
                "com.android.permissioncontroller:id/permission_message"
        );

        new WebDriverWait(appiumDriver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(permissionDialog));

        By allowButton = By.id(
                "com.android.permissioncontroller:id/permission_allow_foreground_only_button"
        );

        new WebDriverWait(appiumDriver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(allowButton))
                .click();


        new WebDriverWait(appiumDriver, Duration.ofSeconds(10))
                .until(ExpectedConditions.invisibilityOfElementLocated(permissionDialog));

        assertPermissionGranted("android.permission.ACCESS_FINE_LOCATION");

        System.out.println("Location permission recovery verified successfully.");
    }
    private void assertPermissionGranted(String permission) {
        String udid = System.getenv("ANDROID_UDIDS");

        Assert.assertNotNull(udid, "ANDROID_UDIDS is not configured.");

        try {
            Process process = new ProcessBuilder(
                    "adb", "-s", udid.trim(),
                    "shell", "dumpsys", "package",
                    "com.mobilefarm.permissiontest"
            ).redirectErrorStream(true).start();

            String output = new String(
                    process.getInputStream().readAllBytes()
            );

            int exitCode = process.waitFor();

            Assert.assertEquals(
                    exitCode, 0,
                    "Unable to retrieve package details."
            );

            Assert.assertTrue(
                    output.contains(permission + ": granted=true"),
                    permission + " was not granted. Check package dump."
            );

            System.out.println(permission + " verified as granted.");

        } catch (Exception e) {
            Assert.fail("Unable to verify permission: " + permission, e);
        }
    }
    private void assertPermissionDenied(String permission) {
        String udid = System.getenv("ANDROID_UDIDS");

        Assert.assertNotNull(udid, "ANDROID_UDIDS is not configured.");

        try {
            Process process = new ProcessBuilder(
                    "adb", "-s", udid.trim(),
                    "shell", "dumpsys", "package",
                    "com.mobilefarm.permissiontest"
            ).redirectErrorStream(true).start();

            String output = new String(
                    process.getInputStream().readAllBytes()
            );

            Assert.assertEquals(
                    process.waitFor(), 0,
                    "Unable to retrieve package details."
            );

            Assert.assertTrue(
                    output.contains(permission + ": granted=false"),
                    permission + " was not denied. Check package dump."
            );

            System.out.println(permission + " verified as denied.");

        } catch (Exception e) {
            Assert.fail("Unable to verify permission denial: " + permission, e);
        }
    }
}
