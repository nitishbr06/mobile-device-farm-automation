
package com.mobilefarm.tests;

import com.mobilefarm.utils.LogcatUtils;

import org.testng.Assert;
import org.testng.annotations.Test;

import java.nio.file.Path;
import java.nio.file.Files;
import io.qameta.allure.Allure;
import java.io.InputStream;

public class LogcatUtilsTest {

    @Test
    public void verifyApplicationCrashExtraction() throws Exception {

        String logcatPath =
                "src/test/resources/testdata/sample-crash-logcat.txt";

        String packageName =
                "com.browserstack.browserstack_android_sample_app";

        String testName = "verifyApplicationCrashExtraction";

        String crashReportPath =
                LogcatUtils.extractApplicationCrash(
                        logcatPath,
                        packageName,
                        testName
                );

        Assert.assertNotNull(
                crashReportPath,
                "Crash report should be generated."
        );

        Path report = Path.of(crashReportPath);

        Assert.assertTrue(
                Files.exists(report),
                "Crash report file should exist."
        );

        String reportContent = Files.readString(report);

        Assert.assertTrue(
                reportContent.contains("ANDROID APPLICATION CRASH DETECTED")
        );

        Assert.assertTrue(
                reportContent.contains("FATAL EXCEPTION")
        );

        Assert.assertTrue(
                reportContent.contains(packageName)
        );

        Assert.assertTrue(
                reportContent.contains("Test crash simulation")
        );

        System.out.println(
                "Crash extraction test passed: " + crashReportPath
        );
        try (InputStream input = Files.newInputStream(report)) {

            Allure.addAttachment(
                    "Synthetic Android Application Crash Report",
                    "text/plain",
                    input,
                    ".txt"
            );
        }
    }

    @Test
    public void verifyUnrelatedApplicationCrashIsIgnored() {

        String logcatPath =
                "src/test/resources/testdata/sample-crash-logcat.txt";

        String unrelatedPackage =
                "com.example.unrelated.application";

        String crashReportPath =
                LogcatUtils.extractApplicationCrash(
                        logcatPath,
                        unrelatedPackage,
                        "verifyUnrelatedApplicationCrashIsIgnored"
                );

        Assert.assertNull(
                crashReportPath,
                "Crash from an unrelated application should be ignored."
        );
    }

}
