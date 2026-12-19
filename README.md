# Mobile Device Farm Automation Framework

A Java-based mobile test automation framework built with **Appium 3, TestNG, Maven, and BrowserStack** to validate Android applications across local physical devices and cloud-based Android infrastructure.

The framework provides configurable device management, reusable Page Object Model architecture, local and remote Appium execution, automated screenshots, Allure reporting, and application-specific crash and ANR diagnostics.

It supports multiple execution targets through a unified device configuration model, with automated execution summaries integrated into the Maven build lifecycle.

## Project Status

- **Local Android execution:** Verified on Samsung Galaxy A06 (SM-A066B), Android 16.
- **BrowserStack cloud execution:** Verified on Google Pixel 8, Android 14.0.
- **Automated test suite:** 14 tests passing, with 0 failures, 0 errors, and 0 skipped tests.
- **Multi-target execution:** Local and BrowserStack targets supported through a unified execution model.
- **Device configuration:** Configurable device names, UDIDs, and Appium system ports.
- **Appium driver management:** ThreadLocal-based local and remote driver management.
- **Screenshot capture:** Verified on local and BrowserStack devices.
- **Allure reporting:** Screenshots, device information, and diagnostic attachments supported.
- **Crash detection:** Application-specific Android crash detection and diagnostic report generation verified.
- **ANR detection:** Application-specific ANR detection and report generation validated using synthetic Logcat data.
- **Real-device crash validation:** Verified on Samsung Galaxy A06.
- **Automated test summary:** Python summary script integrated with Maven's `verify` phase.
- **Sequential multi-target execution:** Verified across local and BrowserStack targets.
- **Parallel execution:** Framework supports data-driven execution targets; stable parallel execution remains under investigation.
- **CI/CD integration:** Planned.

## Key Highlights

- Android automation using Appium 3 and UiAutomator2.
- Local physical Android device execution.
- Cloud-based Android execution using BrowserStack App Automate.
- Unified execution target configuration for local and cloud devices.
- Data-driven TestNG execution.
- Page Object Model implementation.
- ThreadLocal-based Appium driver management.
- Automated screenshot capture on test failures.
- Device-specific execution information in reports.
- Android Logcat collection and diagnostic analysis.
- Application-specific crash and ANR detection.
- Allure reporting with execution evidence.
- Automated Python-based test execution summary.
- Maven-integrated test execution and reporting workflow.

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
| Python 3 | Automated test summary generation |
| Android SDK | Android platform and device tools |
| Git and GitHub | Version control |

## Project Architecture

The framework follows a modular architecture with separate responsibilities for device configuration, driver management, test execution, page objects, diagnostics, and reporting.

```text
mobile-device-farm-automation/
│
├── apps/
│   └── browserstack_android_sample-debug.apk
│
├── src/
│   ├── main/
│   │   └── java/com/mobilefarm/
│   │       ├── base/
│   │       │   └── DriverFactory.java
│   │       │
│   │       ├── config/
│   │       │   ├── DeviceConfig.java
│   │       │   ├── DeviceConfigProvider.java
│   │       │   └── ExecutionTarget.java
│   │       │
│   │       ├── pages/
│   │       │   └── HomePage.java
│   │       │
│   │       └── utils/
│   │           ├── ScreenshotUtils.java
│   │           └── LogcatUtils.java
│   │
│   └── test/
│       └── java/com/mobilefarm/
│           ├── listeners/
│           │   └── TestListener.java
│           │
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

*The tree highlights the main framework components; generated output directories and additional project files may vary.*

### Architecture Components

- **DriverFactory:** Initializes and manages local and BrowserStack Appium sessions using ThreadLocal driver management.
- **ExecutionTarget:** Provides a unified representation of local and BrowserStack execution targets.
- **DeviceConfig:** Stores local Android device configuration details, including device name, UDID, platform version, and system port.
- **DeviceConfigProvider:** Loads and validates device configurations and creates execution targets from environment variables.
- **DeviceDataProvider:** Supplies available local and cloud execution targets to data-driven TestNG tests.
- **BaseTest:** Handles target-aware test setup, Appium session initialization, Android compatibility dialogs, and teardown.
- **Page Objects:** Encapsulate application locators and user interactions using the Page Object Model.
- **ScreenshotUtils:** Captures screenshots and stores execution evidence.
- **LogcatUtils:** Collects Android Logcat, identifies application-specific fatal exceptions and ANR events, and generates diagnostic reports.
- **TestListener:** Manages TestNG lifecycle events and attaches screenshots, device information, Logcat, crash reports, and ANR reports to Allure.
- **TestNG:** Manages test suites, data providers, and execution configuration.
- **Python Test Summary:** Parses Maven Surefire XML results and generates a device-wise execution summary.
- **Maven:** Manages dependencies, test execution, packaging, and automated summary generation during the `verify` phase.
- **BrowserStack Integration:** Creates remote Android sessions through BrowserStack App Automate using configurable device capabilities.

## Prerequisites

Install and configure the following tools:

- Java Development Kit 21
- Apache Maven 3.9+
- Android Studio or Android SDK command-line tools
- Android SDK Platform Tools (`adb`)
- Appium 3
- UiAutomator2 Appium driver
- Python 3
- Allure Commandline
- Git
- A physical Android device with USB debugging enabled, or a BrowserStack App Automate account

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

Configure the application path:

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

## Local Android Setup

The framework supports local Android execution through Appium 3 and a connected Android device.

### 1. Connect an Android Device

Enable Developer Options and USB Debugging on the Android device, connect it through USB, and verify the connection:

```bash
adb devices
```

The device should appear with the status `device`.

### 2. Configure Environment Variables

Configure the local device details:

```bash
export ANDROID_DEVICE_NAMES="SM-A066B"
export ANDROID_UDIDS="<ANDROID_DEVICE_UDID>"
export ANDROID_SYSTEM_PORTS="8200"
export ANDROID_PLATFORM_VERSION="16"
export APP_PATH="$PWD/apps/browserstack_android_sample-debug.apk"
export EXECUTION_MODE="local"
```

Replace `<ANDROID_DEVICE_UDID>` with the value returned by `adb devices`.

For multiple local devices, provide corresponding device names, UDIDs, and system ports in the format expected by the device configuration provider.

### 3. Run Local Tests

```bash
mvn clean verify
```

The framework initializes the local Appium session, executes the configured TestNG suite, collects test evidence, and generates the automated execution summary.

## BrowserStack Cloud Execution

The framework supports Android cloud execution through BrowserStack App Automate.

### 1. Configure BrowserStack Credentials

Set the following environment variables:

```bash
export BROWSERSTACK_USERNAME="<YOUR_BROWSERSTACK_USERNAME>"
export BROWSERSTACK_ACCESS_KEY="<YOUR_BROWSERSTACK_ACCESS_KEY>"
export BROWSERSTACK_APP_ID="<YOUR_BROWSERSTACK_APP_ID>"
```

Do not commit credentials or access keys to source control.

### 2. Configure the Cloud Device

The default cloud device configuration is:

```bash
export BS_DEVICE_NAME="Google Pixel 8"
export BS_OS_VERSION="14.0"
```

These values can be changed to select another supported BrowserStack Android device and OS version.

### 3. Execute the Hybrid Test Suite

With local Android configuration and BrowserStack environment variables available, run:

```bash
mvn clean verify
```

The unified execution target provider supplies the configured local and BrowserStack targets to the data-driven tests.

The framework initializes the corresponding Appium sessions, executes the target-aware tests, captures screenshots, and closes the sessions.

**Note:** Sequential local and BrowserStack execution has been verified. Stable parallel execution is still under investigation.

## Test Execution and Validation

The project uses TestNG to organize and execute the automation suite.

The configured TestNG suite includes:

- Device configuration validation.
- Logcat utility tests.
- Device execution tests.
- Home page functional tests.
- Device-aware home page tests.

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

### Test Execution Summary

The Python summary script reads Maven Surefire XML results and reports the overall execution status and device-wise test execution information.

It is integrated into Maven's `verify` lifecycle.

Run it manually with:

```bash
python3 print-test-summary.py
```

### Latest Verified Execution

| Metric | Result |
|---|---:|
| Total tests | 14 |
| Passed | 14 |
| Failed | 0 |
| Errors | 0 |
| Skipped | 0 |
| Build status | SUCCESS |

### Verified Device Coverage

| Device | Execution Environment | Android Version | Device-aware Test Invocations |
|---|---|---|---:|
| Samsung Galaxy A06 (SM-A066B) | Local | 16 | 1 passed |
| Google Pixel 8 | BrowserStack | 14.0 | 1 passed |

The 14-test result represents the complete configured TestNG suite. The device coverage table reports the device-aware test invocations, not 14 separate tests per device.

## Allure Reporting

The framework uses Allure to provide execution reports and diagnostic evidence.

The TestNG listener attaches available execution information, including:

- Screenshots.
- Device information.
- Android Logcat.
- Application crash diagnostics.
- ANR diagnostic reports.

### Generate the Allure Report

After executing the tests:

```bash
allure generate target/allure-results --clean -o reports/allure-report
```

### Open the Report

```bash
allure open reports/allure-report
```

Allure results are stored in:

```text
target/allure-results/
```

Generated HTML reports are stored in:

```text
reports/allure-report/
```

## Android Diagnostics

### Logcat Collection

The framework collects Android Logcat output to help investigate application failures.

### Application Crash Detection

`LogcatUtils` identifies application-specific fatal exceptions and generates diagnostic evidence.

Real-device crash detection has been verified on the Samsung Galaxy A06.

### ANR Detection

The framework identifies Android Application Not Responding events and generates diagnostic reports.

ANR detection and report generation have been validated using synthetic Logcat data. Real-device ANR validation remains a future validation task.

### Screenshots

Screenshots are captured during test execution and attached to Allure reports where applicable.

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
| Screenshot capture | Verified |
| Allure reporting | Implemented |
| Logcat collection | Implemented |
| Application crash detection | Verified on physical device |
| ANR detection | Synthetic Logcat validation completed |
| Automated test summary | Implemented |
| Stable parallel multi-device execution | In progress |
| Real-device ANR validation | Planned |
| Android OS and device matrix expansion | Planned |
| Permission and orientation testing | Planned |
| Network-condition testing | Planned |
| CI/CD integration | Planned |

## Future Enhancements

- Improve parallel execution stability across local and cloud devices.
- Expand the Android device and OS compatibility matrix.
- Add automated permission and orientation test coverage.
- Introduce network-condition testing.
- Validate ANR detection on a physical Android device.
- Integrate the framework with a CI/CD pipeline.
- Enhance execution analytics and device-wise reporting.

## Author

**Nitish Bharadwaj R.**

Senior QA Engineer | Mobile Automation | API Testing | AI Voice & Chatbot Evaluation

GitHub: https://github.com/nitishbr06

---

*This project is actively maintained and demonstrates a modular approach to Android mobile automation across local physical devices and cloud-based device infrastructure.*