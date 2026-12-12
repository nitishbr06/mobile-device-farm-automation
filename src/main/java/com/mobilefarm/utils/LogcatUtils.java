
package com.mobilefarm.utils;

import io.appium.java_client.AppiumDriver;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.TimeUnit;

public final class LogcatUtils {

    private LogcatUtils() {
        // Prevent object creation
    }

    public static String captureLogcat(
            AppiumDriver driver,
            String testName
    ) {

        if (driver == null) {
            System.err.println(
                    "Logcat capture skipped: Appium driver unavailable."
            );
            return null;
        }

        try {
            String udid = String.valueOf(
                    driver.getCapabilities().getCapability("udid")
            );

            if (udid.isBlank() || "null".equals(udid)) {
                System.err.println(
                        "Logcat capture skipped: Device UDID unavailable."
                );
                return null;
            }

            Path logDirectory = Path.of("logs", "logcat");
            Files.createDirectories(logDirectory);

            String timestamp = LocalDateTime.now().format(
                    DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss")
            );

            String safeTestName = testName.replaceAll(
                    "[^a-zA-Z0-9_-]", "_"
            );

            Path logFile = logDirectory.resolve(
                    safeTestName + "_" + timestamp + ".txt"
            );

            Process process = new ProcessBuilder(
                    "adb",
                    "-s",
                    udid,
                    "logcat",
                    "-d",
                    "-t",
                    "1000"
            )
                    .redirectErrorStream(true)
                    .redirectOutput(logFile.toFile())
                    .start();

            boolean completed = process.waitFor(
                    15,
                    TimeUnit.SECONDS
            );

            if (!completed) {
                process.destroyForcibly();

                System.err.println(
                        "Logcat capture timed out for: " + udid
                );
                return null;
            }

            if (process.exitValue() != 0) {
                System.err.println(
                        "Logcat capture failed. Exit code: "
                                + process.exitValue()
                );
                return null;
            }

            System.out.println(
                    "Logcat captured: " + logFile
            );

            return logFile.toString();

        } catch (Exception e) {

            System.err.println(
                    "Logcat capture failed: " + e.getMessage()
            );

            return null;
        }
    }
}
