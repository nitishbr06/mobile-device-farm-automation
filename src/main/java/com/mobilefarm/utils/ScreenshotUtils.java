
package com.mobilefarm.utils;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.OutputType;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class ScreenshotUtils {

    private ScreenshotUtils() {
    }

    public static String captureScreenshot(
            AppiumDriver driver,
            String testName
    ) {

        if (driver == null) {
            System.err.println("Screenshot skipped: Driver is null.");
            return null;
        }

        try {
            File source = driver.getScreenshotAs(OutputType.FILE);

            String timestamp = LocalDateTime.now().format(
                    DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss_SSS")
            );

            Path directory = Paths.get("screenshots");
            Files.createDirectories(directory);

            Path destination = directory.resolve(
                    testName + "_" + timestamp + ".png"
            );

            Files.copy(source.toPath(), destination);

            System.out.println("Screenshot saved: " + destination);

            return destination.toString();

        } catch (IOException e) {
            System.err.println(
                    "Screenshot capture failed: " + e.getMessage()
            );

            return null;
        }
    }
}
