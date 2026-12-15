
package com.mobilefarm.utils;

import io.appium.java_client.AppiumDriver;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.TimeUnit;
import java.nio.charset.StandardCharsets;
import java.util.List;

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
                    DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss_SSS")
            );

            String safeUdid = udid.replaceAll(
                    "[^a-zA-Z0-9_-]", "_"
            );

            String safeTestName = testName.replaceAll(
                    "[^a-zA-Z0-9_-]", "_"
            );

            Path logFile = logDirectory.resolve(
                    safeTestName + "_" + safeUdid + "_" + timestamp + ".txt"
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
    public static String extractApplicationCrash(
            String logcatPath,
            String packageName,
            String testName
    ) {

        try {
            Path logFile = Path.of(logcatPath);

            if (!Files.exists(logFile)) {
                System.err.println("Crash detection skipped: Logcat file not found.");
                return null;
            }

            List<String> lines = Files.readAllLines(
                    logFile,
                    StandardCharsets.UTF_8
            );

            for (int i = 0; i < lines.size(); i++) {

                if (!lines.get(i).contains("FATAL EXCEPTION")) {
                    continue;
                }

                int start = Math.max(0, i - 2);
                int end = Math.min(lines.size(), i + 80);

                List<String> crashLines = lines.subList(start, end);

                boolean belongsToApplication = crashLines.stream()
                        .anyMatch(line -> line.contains(packageName));

                if (!belongsToApplication) {
                    continue;
                }

                Path crashDirectory = Path.of("logs", "crashes");
                Files.createDirectories(crashDirectory);

                String timestamp = LocalDateTime.now().format(
                        DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss")
                );

                String safeTestName = testName.replaceAll(
                        "[^a-zA-Z0-9_-]", "_"
                );

                Path crashReport = crashDirectory.resolve(
                        safeTestName + "_crash_" + timestamp + ".txt"
                );

                StringBuilder report = new StringBuilder();

                report.append("ANDROID APPLICATION CRASH DETECTED\n");
                report.append("Test Name: ").append(testName).append("\n");
                report.append("Package: ").append(packageName).append("\n");
                report.append("Detection Time: ").append(timestamp).append("\n\n");
                report.append("CRASH DETAILS:\n\n");

                for (String line : crashLines) {

                    if (line.contains("AndroidRuntime")
                            || line.contains("Process:")
                            || line.contains("FATAL EXCEPTION")) {

                        report.append(line).append("\n");
                    }
                }

                Files.writeString(
                        crashReport,
                        report.toString(),
                        StandardCharsets.UTF_8
                );

                System.out.println(
                        "Application crash detected: " + crashReport
                );

                return crashReport.toString();
            }

            System.out.println(
                    "No application crash detected for: " + packageName
            );

            return null;

        } catch (Exception e) {

            System.err.println(
                    "Crash extraction failed: " + e.getMessage()
            );

            return null;
        }
    }
    public static String extractApplicationAnr(
            String logcatPath,
            String packageName,
            String testName
    ) {

        try {
            Path logFile = Path.of(logcatPath);

            if (!Files.exists(logFile)) {
                System.err.println("ANR detection skipped: Logcat file not found.");
                return null;
            }

            List<String> lines = Files.readAllLines(
                    logFile,
                    StandardCharsets.UTF_8
            );

            for (int i = 0; i < lines.size(); i++) {

                String currentLine = lines.get(i);

                if (!currentLine.contains("ANR in ")
                        || !currentLine.contains(packageName)) {
                    continue;
                }

                int start = Math.max(0, i - 2);
                int end = Math.min(lines.size(), i + 80);

                List<String> anrLines = lines.subList(start, end);

                Path anrDirectory = Path.of("logs", "anr");
                Files.createDirectories(anrDirectory);

                String timestamp = LocalDateTime.now().format(
                        DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss")
                );

                String safeTestName = testName.replaceAll(
                        "[^a-zA-Z0-9_-]", "_"
                );

                Path anrReport = anrDirectory.resolve(
                        safeTestName + "_anr_" + timestamp + ".txt"
                );

                StringBuilder report = new StringBuilder();

                report.append("ANDROID APPLICATION ANR DETECTED\n");
                report.append("Test Name: ").append(testName).append("\n");
                report.append("Package: ").append(packageName).append("\n");
                report.append("Detection Time: ").append(timestamp).append("\n\n");
                report.append("ANR DETAILS:\n\n");

                for (String line : anrLines) {
                    report.append(line).append("\n");
                }

                Files.writeString(
                        anrReport,
                        report.toString(),
                        StandardCharsets.UTF_8
                );

                System.out.println(
                        "Application ANR detected: " + anrReport
                );

                return anrReport.toString();
            }

            System.out.println(
                    "No application ANR detected for: " + packageName
            );

            return null;

        } catch (Exception e) {

            System.err.println(
                    "ANR extraction failed: " + e.getMessage()
            );

            return null;
        }
    }
}
