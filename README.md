# Mobile Device Farm Automation Framework

A Java-based mobile test automation framework built with **Appium 3, Java 21, TestNG, Maven, and BrowserStack** to validate Android applications across local physical devices and cloud-based Android infrastructure.

The framework provides configurable device management, parallel multi-device execution, reusable Page Object Model architecture, local and remote Appium sessions, automated screenshots, Allure reporting, and Android crash and ANR diagnostics.

It supports multiple execution targets through a unified device configuration model, with automated execution summaries and GitHub Actions CI/CD integration.

## Project Status

- **Local Android execution:** Verified on Samsung Galaxy A06 (SM-A066B), Android 16.
- **BrowserStack cloud execution:** Verified across four Android devices.
- **Android OS coverage:** Android 13, 14, and 15.
- **Automated test suite:** 27 tests passed, 0 failures, 0 errors, 0 skipped in the latest verified run.
- **Parallel execution:** Successfully verified across multiple BrowserStack devices.
- **Device configuration:** Configurable device names, UDIDs, platform versions, and Appium system ports.
- **Execution architecture:** Unified local and BrowserStack execution targets.
- **Duplicate target validation:** Duplicate BrowserStack device/OS combinations are rejected.
- **Screenshot capture:** Supported on local and BrowserStack devices.
- **Allure reporting:** Screenshots, device information, and diagnostic attachments supported.
- **Crash detection:** Application-specific crash detection verified on a physical Android device.
- **ANR detection:** Detection and report generation validated using synthetic Logcat data.
- **Automated test summary:** Python summary script integrated with Maven's `verify` phase.
- **CI/CD:** GitHub Actions workflow successfully verified.
- **Allure report:** Published through GitHub Pages.

## Key Highlights

- Android automation using Appium 3 and UiAutomator2.
- Local physical Android device execution.
- BrowserStack App Automate cloud execution.
- Parallel execution across multiple cloud devices.
- Configurable Android device and OS compatibility matrix.
- Unified execution target model for local and cloud devices.
- Data-driven TestNG execution.
- ThreadLocal-based Appium driver management.
- Page Object Model implementation.
- Automated screenshot capture and Allure attachments.
- Android Logcat collection and diagnostic analysis.
- Application-specific crash and ANR detection.
- Duplicate device/OS configuration validation.
- Python-based execution summary.
- Maven-integrated test execution and reporting.
- GitHub Actions CI/CD integration.

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 21 | Programming language |
| Appium 3.6.0 | Mobile automation server |
| Appium Java Client 10.0.0 | Java client for Appium |
| UiAutomator2 8.2.2 | Android automation driver |
| Selenium | WebDriver infrastructure |
| TestNG 7.11.0 | Test execution and data providers |
| Maven 3.9+ | Build and dependency management |
| BrowserStack App Automate | Cloud device execution |
| Allure 2.29.1 | Test reporting |
| Python 3 | Automated test summary |
| Android SDK | Android platform and device tools |
| GitHub Actions | CI/CD automation |
| Git and GitHub | Version control |

## Project Architecture

```text
mobile-device-farm-automation/
│
├── .github/
│   └── workflows/
│       └── e2e.yml
│
├── apps/
│   └── browserstack_android_sample-debug.apk
│
├── src/
│   ├── main/
│   │   └── java/com/mobilefarm/
│   │       ├── base/
│   │       │   └── DriverFactory.java
│   │       ├── config/
│   │       │   ├── DeviceConfig.java
│   │       │   ├── DeviceConfigProvider.java
│   │       │   └── ExecutionTarget.java
│   │       ├── pages/
│   │       │   └── HomePage.java
│   │       └── utils/
│   │           ├── ScreenshotUtils.java
│   │           └── LogcatUtils.java
│   │
│   └── test/
│       └── java/com/mobilefarm/
│           ├── listeners/
│           │   └── TestListener.java
│           └── tests/
│               ├── BaseTest.java
│               ├── DeviceConfigProviderTest.java
│               ├── DeviceExecutionTest.java
│               ├── DeviceDataProvider.java
│               ├── DeviceAwareHomePageTest.java
│               ├── HomePageTest.java
│               └── LogcatUtilsTest.java
│
├── logs/
├── log/
├── screenshots/
├── reports/
│
├── testng.xml
├── pom.xml
├── print-test-summary.py
└── README.md
```

*The tree highlights the main framework components. Additional files and generated output directories may vary.*

### Architecture Components

- **DriverFactory:** Initializes and manages local and BrowserStack Appium sessions using ThreadLocal driver management.
- **ExecutionTarget:** Provides a unified representation of local and BrowserStack execution targets.
- **DeviceConfig:** Stores local Android device configuration details.
- **DeviceConfigProvider:** Loads, validates, and creates execution targets from environment variables.
- **DeviceDataProvider:** Supplies configured execution targets to parallel TestNG data providers.
- **BaseTest:** Handles target-aware setup, driver initialization, compatibility dialogs, and teardown.
- **Page Objects:** Encapsulate application locators and interactions using the Page Object Model.
- **ScreenshotUtils:** Captures screenshots and stores execution evidence.
- **LogcatUtils:** Collects Android Logcat and identifies application-specific fatal exceptions and ANR events.
- **TestListener:** Attaches screenshots, device information, Logcat, crash reports, and ANR reports to Allure.
- **TestNG:** Manages test suites, data providers, and parallel execution.
- **Python Test Summary:** Parses Maven Surefire XML results and generates device-wise execution summaries.
- **Maven:** Manages dependencies, test execution, and automated summary generation.
- **BrowserStack Integration:** Creates remote Android sessions through BrowserStack App Automate.

## Prerequisites

Install and configure:

- Java Development Kit 21
- Apache Maven 3.9+
- Android Studio or Android SDK command-line tools
- Android SDK Platform Tools (`adb`)
- Node.js and npm
- Appium 3
- UiAutomator2 Appium driver
- Python 3
- Allure Commandline
- Git

You also need either a physical Android device with USB debugging enabled or a BrowserStack App Automate account.

### Install Appium and UiAutomator2

```bash
npm install -g appium
appium driver install uiautomator2
```

Verify the installation:

```bash
appium --version
appium driver list --installed
java -version
mvn -version
python3 --version
```

## Getting Started

### 1. Clone the Repository

```bash
git clone https://github.com/nitishbr06/mobile-device-farm-automation.git
cd mobile-device-farm-automation
```

### 2. Configure the Android Application

The framework uses the sample Android application included in the repository:

```text
apps/browserstack_android_sample-debug.apk
```

Set the application path:

```bash
export APP_PATH="$PWD/apps/browserstack_android_sample-debug.apk"
```

### 3. Start the Appium Server

```bash
appium
```

Default local Appium server URL:

```text
http://127.0.0.1:4723
```

## Local Android Execution

### 1. Connect an Android Device

Enable Developer Options and USB Debugging, connect the device, and verify:

```bash
adb devices
```

The device should appear with the status `device`.

### 2. Configure Environment Variables

```bash
export ANDROID_DEVICE_NAMES="SM-A066B"
export ANDROID_UDIDS="<ANDROID_DEVICE_UDID>"
export ANDROID_SYSTEM_PORTS="8200"
export ANDROID_PLATFORM_VERSION="16"
export APP_PATH="$PWD/apps/browserstack_android_sample-debug.apk"
export EXECUTION_MODE="local"
```

Replace `<ANDROID_DEVICE_UDID>` with the value returned by `adb devices`.

For multiple local devices, provide corresponding device names, UDIDs, and system ports according to the device configuration provider's expected format.

### 3. Run Local Tests

```bash
mvn clean verify
```

## BrowserStack Cloud Execution

The framework supports cloud execution through BrowserStack App Automate.

### 1. Configure BrowserStack Credentials

Set these environment variables:

```bash
export BROWSERSTACK_USERNAME="<YOUR_BROWSERSTACK_USERNAME>"
export BROWSERSTACK_ACCESS_KEY="<YOUR_BROWSERSTACK_ACCESS_KEY>"
export BROWSERSTACK_APP_ID="<YOUR_BROWSERSTACK_APP_ID>"
```

Never commit BrowserStack credentials or access keys to source control.

### 2. Configure a Single Cloud Device

For a single-device execution:

```bash
export BS_DEVICE_NAME="Google Pixel 8"
export BS_OS_VERSION="14.0"
```

### 3. Configure a Multi-Device Android Matrix

The framework supports multiple BrowserStack execution targets through comma-separated environment variables.

Latest verified matrix:

```bash
export BS_DEVICE_NAMES="Google Pixel 8,Google Pixel 7,Samsung Galaxy S23,Google Pixel 9"
export BS_OS_VERSIONS="14.0,13.0,13.0,15.0"
```

| Device | Android Version |
|---|---:|
| Google Pixel 8 | 14.0 |
| Google Pixel 7 | 13.0 |
| Samsung Galaxy S23 | 13.0 |
| Google Pixel 9 | 15.0 |

The device and OS entries are paired by their positions in the two comma-separated lists.

The framework validates duplicate BrowserStack device/OS combinations before execution.

### 4. Execute the Multi-Device Test Suite

```bash
mvn clean verify
```

The framework creates the configured Appium sessions, distributes data-driven tests across execution targets, captures execution evidence, and closes the sessions.

## Test Execution and Validation

The project uses TestNG to organize and execute the automation suite.

The configured suite covers:

- Device configuration validation.
- TestNG data provider validation.
- Duplicate device configuration validation.
- Device-specific execution.
- Home page functional tests.
- Device-aware home page tests.
- Logcat utility and diagnostic validation.

### Run the Complete Test Suite

```bash
mvn clean verify
```

### Run Tests Without Cleaning Previous Build Output

```bash
mvn test
```

### Run a Specific TestNG Suite

```bash
mvn test -Dsurefire.suiteXmlFiles=testng.xml
```

### Generate the Automated Test Summary

The Python summary script reads Maven Surefire XML results and reports overall execution status and device-wise coverage.

It is integrated into Maven's `verify` lifecycle.

Run it manually:

```bash
python3 print-test-summary.py
```

### Latest Verified Execution

| Metric | Result |
|---|---:|
| Total tests | 27 |
| Passed | 27 |
| Failed | 0 |
| Errors | 0 |
| Skipped | 0 |
| Build status | SUCCESS |

**Runtime:** Approximately 2 minutes 24 seconds.

### Verified Device Coverage

| Device | Environment | Android |
|---|---|---:|
| Google Pixel 8 | BrowserStack | 14.0 |
| Google Pixel 7 | BrowserStack | 13.0 |
| Samsung Galaxy S23 | BrowserStack | 13.0 |
| Google Pixel 9 | BrowserStack | 15.0 |

The device-wise summary reports successful device-aware test invocations. It should not be interpreted as 27 independent tests executed on every device.

Local execution has also been verified separately on the Samsung Galaxy A06 (SM-A066B), Android 16.

## Parallel Execution

Parallel execution is implemented using TestNG data providers and ThreadLocal Appium driver management.

The framework supports:

- Multiple configured execution targets.
- Independent Appium sessions.
- Local and BrowserStack target identification.
- Parallel cloud-device execution.
- Device-specific execution information.
- Session teardown after test execution.

Parallel execution has been successfully verified across the four-device BrowserStack matrix.

## Allure Reporting

Allure provides execution reports and diagnostic evidence.

The TestNG listener attaches available execution information, including:

- Screenshots.
- Device information.
- Android Logcat.
- Application crash diagnostics.
- ANR diagnostic reports.

### Generate the Allure Report

```bash
allure generate target/allure-results --clean -o reports/allure-report
```

### Open the Report

```bash
allure open reports/allure-report
```

Allure results:

```text
target/allure-results/
```

Generated HTML reports:

```text
reports/allure-report/
```

### Published Allure Report

[View the Mobile Device Farm Automation Allure Report](https://nitishbr06.github.io/mobile-device-farm-automation/)

## Android Diagnostics

### Logcat Collection

The framework collects Android Logcat output to help investigate application failures.

### Application Crash Detection

`LogcatUtils` identifies application-specific fatal exceptions and generates diagnostic evidence.

Real-device crash detection has been verified on the Samsung Galaxy A06.

### ANR Detection

The framework identifies Android Application Not Responding events and generates diagnostic reports.

ANR detection and report generation have been validated using synthetic Logcat data. Real-device ANR validation remains pending.

### Screenshots

Screenshots are captured during test execution and attached to Allure reports where applicable.

## CI/CD Integration

The project uses GitHub Actions to automate build and test execution.

The workflow is maintained in:

```text
.github/workflows/e2e.yml
```

The latest committed changes have been pushed to the `main` branch, and the GitHub Actions workflow has completed successfully.

[View GitHub Actions Workflow Runs](https://github.com/nitishbr06/mobile-device-farm-automation/actions)

## Project Roadmap

| Feature | Status |
|---|---|
| Appium framework foundation | Completed |
| Page Object Model | Completed |
| Local Android execution | Verified |
| BrowserStack cloud execution | Verified |
| Unified execution target model | Completed |
| Data-driven TestNG execution | Implemented |
| ThreadLocal driver management | Implemented |
| Parallel multi-device execution | Verified |
| Android 13/14/15 device matrix | Verified |
| Duplicate device/OS validation | Completed |
| Screenshot capture | Verified |
| Allure reporting | Implemented |
| Logcat collection | Implemented |
| Physical-device crash detection | Verified |
| Synthetic ANR validation | Verified |
| Automated test summary | Implemented |
| GitHub Actions CI/CD | Verified |
| Real-device ANR validation | Planned |
| Runtime permission testing | Planned |
| Keyboard interaction testing | Planned |
| Portrait/landscape orientation testing | Planned |
| App background/foreground lifecycle testing | Planned |
| Network-condition testing | Planned |
| Further Android device/OS expansion | Planned |

## Future Enhancements

- Add runtime permission handling and validation.
- Automate keyboard interactions and dismissal.
- Validate portrait and landscape orientation changes.
- Test application background and foreground lifecycle behavior.
- Introduce network-condition testing.
- Validate ANR detection on a physical Android device.
- Expand Android device and OS compatibility coverage.
- Enhance execution analytics and device-wise reporting.

## Author

**Nitish Bharadwaj R.**

Senior QA Engineer | Mobile Automation | API Testing | AI Voice & Chatbot Evaluation

GitHub: [https://github.com/nitishbr06](https://github.com/nitishbr06)

---

*This project demonstrates a modular approach to Android mobile automation across local physical devices and cloud-based device infrastructure, with parallel execution, diagnostic reporting, and CI/CD integration.*