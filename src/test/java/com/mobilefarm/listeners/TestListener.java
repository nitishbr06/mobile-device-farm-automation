
    package com.mobilefarm.listeners;

    import com.mobilefarm.config.ExecutionTarget;
    import com.mobilefarm.base.DriverFactory;
    import com.mobilefarm.utils.ScreenshotUtils;
    import com.mobilefarm.utils.LogcatUtils;

    import io.appium.java_client.AppiumDriver;
    import io.qameta.allure.Allure;

    import org.testng.ITestListener;
    import org.testng.ITestResult;

    import java.io.File;
    import java.io.FileInputStream;
    import java.io.IOException;

    public class TestListener implements ITestListener {

        @Override
        public void onTestSuccess(ITestResult result) {

            attachDeviceInformation();
            String testName = result.getMethod().getMethodName();

            System.out.println("TEST PASSED: " + testName);

            captureAndAttachScreenshot(testName);
        }

        @Override
        public void onTestFailure(ITestResult result) {

            attachDeviceInformation();

            String testName = result.getMethod().getMethodName();

            System.err.println("TEST FAILED: " + testName);
            System.err.println("Failure reason: " + result.getThrowable());

            captureAndAttachScreenshot(testName);
            captureAndAttachLogcat(testName, result);
        }

        @Override
        public void onTestSkipped(ITestResult result) {

            System.out.println(
                    "TEST SKIPPED: "
                            + result.getMethod().getMethodName()
            );
        }
        private void attachDiagnosticReport(String path, String attachmentName) {

            if (path == null) {
                return;
            }
            File reportFile = new File(path);

            if (!reportFile.isFile()) {
                System.err.println("Diagnostic report not found: " + path);
                return;
            }

            try (FileInputStream input =
                         new FileInputStream(reportFile))
            {

                Allure.addAttachment(
                        attachmentName,
                        "text/plain",
                        input,
                        ".txt"
                );

            } catch (IOException e) {
                System.err.println(
                        "Diagnostic attachment failed: " + e.getMessage()
                );
            }
        }

        private void captureAndAttachScreenshot(String testName) {

            AppiumDriver driver = DriverFactory.getDriver();

            if (driver == null) {
                System.err.println(
                        "Screenshot skipped: Appium driver is unavailable."
                );
                return;
            }

            String screenshotPath =
                    ScreenshotUtils.captureScreenshot(driver, testName);

            if (screenshotPath != null) {
                attachScreenshot(screenshotPath, testName);
            }
        }

        private void captureAndAttachLogcat(
                String testName,
                ITestResult result
        ){
            Object[] parameters = result.getParameters();

            boolean isBrowserStack = false;

            if (parameters != null) {
                for (Object parameter : parameters) {
                    if (parameter instanceof ExecutionTarget) {
                        ExecutionTarget target = (ExecutionTarget) parameter;
                        isBrowserStack = target.isBrowserStack();
                        break;
                    }
                }
            }

            if (isBrowserStack) {
                System.out.println(
                        "Logcat capture skipped: BrowserStack cloud device."
                );
                return;
            }

            AppiumDriver driver = DriverFactory.getDriver();

            if (driver == null) {
                return;
            }

            String logcatPath = LogcatUtils.captureLogcat(driver, testName);

            if (logcatPath == null) {
                return;
            }

            try (FileInputStream input =
                         new FileInputStream(new File(logcatPath))) {

                Allure.addAttachment(
                        testName + " Android Logcat",
                        "text/plain",
                        input,
                        ".txt"
                );

            } catch (IOException e) {
                System.err.println(
                        "Logcat attachment failed: " + e.getMessage()
                );
            }

            String packageName =
                    "com.browserstack.browserstack_android_sample_app";

            attachDiagnosticReport(
                    LogcatUtils.extractApplicationCrash(
                            logcatPath, packageName, testName
                    ),
                    testName + " Application Crash Report"
            );

            attachDiagnosticReport(
                    LogcatUtils.extractApplicationAnr(
                            logcatPath, packageName, testName
                    ),
                    testName + " Application ANR Report"
            );

        }

        private void attachDeviceInformation() {

            AppiumDriver driver = DriverFactory.getDriver();

            if (driver == null) {
                return;
            }

            Allure.parameter(
                    "Device Name",
                    String.valueOf(driver.getCapabilities().getCapability("deviceName"))
            );

            Allure.parameter(
                    "Platform",
                    String.valueOf(
                            driver.getCapabilities().getCapability("platformName")
                    )
            );

            Allure.parameter(
                    "Platform Version",
                    String.valueOf(driver.getCapabilities()
                            .getCapability("platformVersion"))
            );

            Object udid = driver.getCapabilities().getCapability("udid");

            if (udid != null) {
                Allure.parameter("Device UDID", String.valueOf(udid));
            }
        }

        private void attachScreenshot(String path, String testName) {

            try (FileInputStream input =
                         new FileInputStream(new File(path))) {

                Allure.addAttachment(
                        testName + " Screenshot",
                        "image/png",
                        input,
                        ".png"
                );

                System.out.println(
                        "Screenshot attached to Allure: " + path
                );

            } catch (IOException e) {

                System.err.println(
                        "Allure attachment failed: " + e.getMessage()
                );
            }
        }

    }
