# Mobile Device Farm Automation Framework

A scalable mobile test automation framework built using **Java, Appium, TestNG, Maven, and BrowserStack** to automate Android application testing across local devices and cloud-based device infrastructure.

The framework is designed to support reliable mobile test execution, reusable Page Object Model (POM) architecture, automated screenshots, test reporting, and future parallel execution across multiple devices.



## Project Status

- Local Android automation: Implemented and verified on Samsung Galaxy A06 (SM-A066B), Android 16.
- Appium integration: Verified with Appium 3 and UiAutomator2.
- TestNG execution: 13 automated tests passed, 0 failures, 0 errors, and 0 skipped (15 December 2026).
- Device configuration and connected-device filtering: Implemented and verified.
- Device-specific local execution: Verified.
- Automatic screenshot capture: Verified on successful and failed UI tests.
- Android Logcat capture on test failure: Implemented and verified on a physical Android device.
- Device-specific Logcat filenames: Include test name, device UDID, and millisecond timestamp.
- Application-specific crash detection: Implemented and validated using synthetic Logcat data and controlled real-device crash evidence.
- Application-specific ANR detection: Implemented and validated using synthetic Logcat data.
- Crash and ANR report generation with Allure attachments: Verified.
- Allure reporting: Generated and verified with screenshots, device information, and diagnostic attachments.
- BrowserStack cloud execution: Implemented and verified on Google Pixel 8, Android 14.0.
- BrowserStack screenshot capture and device information in Allure: Verified.
- Parallel multi-device execution: Planned; actual parallel execution across multiple physical devices is not yet verified.
- CI/CD integration: Planned.

## Key Highlights

- Java 21-based Android mobile automation framework.
- Appium 3 with UiAutomator2 for Android automation.
- TestNG-based test execution and lifecycle management.
- Page Object Model (POM) for maintainable test design.
- Maven-based build and dependency management.
- ThreadLocal-based Appium driver management.
- Configurable device execution using device name, UDID, and system port.
- Connected-device filtering for device-aware test execution.
- Support for local Android and BrowserStack cloud execution.
- Android Logcat capture on test failure.
- Application-specific crash detection using AndroidRuntime logs.
- Application-specific ANR detection using ActivityManager logs.
- Separate crash and ANR diagnostic report generation.
- Allure reports with screenshots, device information, and diagnostic attachments.
- Separate TestNG suites for local and BrowserStack execution.
- Device-specific Logcat filenames for diagnostic traceability.
- Multi-device execution architecture designed for independent device configurations.


## Technology Stack

| Technology | Purpose |
|---|---|
| Java 21 | Programming language |
| Appium 3 | Mobile automation server |
| UiAutomator2 | Android automation driver |
| Appium Java Client 10.0.0 | Java client for Appium interactions |
| TestNG 7.11.0 | Test execution, assertions, and lifecycle management |
| Maven | Build and dependency management |
| Selenium | WebDriver-based element interactions and wait mechanisms |
| Allure 2.29.1 | Test reporting and execution evidence |
| BrowserStack App Automate | Cloud-based Android device execution |
| Git & GitHub | Version control and collaboration |

## Project Architecture

The framework follows a layered structure to promote maintainability, reusability, and separation of concerns.

```text
mobile-device-farm-automation/
│
├── apps/
│   └── browserstack_android_sample-debug.apk
│
├── docs/
│   └── assets/
│       └── initial-app-screen.png
│
├── src/
│   ├── main/
│   │   └── java/com/mobilefarm/
│   │       ├── base/
│   │       │   └── DriverFactory.java
│   │       ├── config/
│   │       │   ├── DeviceConfig.java
│   │       │   └── DeviceConfigProvider.java
│   │       ├── pages/
│   │       │   └── HomePage.java
│   │       └── utils/
│   │           ├── LogcatUtils.java
│   │           └── ScreenshotUtils.java
│   │
│   └── test/
│       ├── java/com/mobilefarm/
│       │   ├── listeners/
│       │   │   └── TestListener.java
│       │   └── tests/
│       │       ├── BaseTest.java
│       │       ├── DeviceAwareHomePageTest.java
│       │       ├── DeviceConfigProviderTest.java
│       │       ├── DeviceDataProvider.java
│       │       ├── DeviceExecutionTest.java
│       │       ├── HomePageTest.java
│       │       └── LogcatUtilsTest.java
│       │
│       └── resources/
│           └── testdata/
│               ├── real-device-crash-logcat.txt
│               ├── sample-anr-logcat.txt
│               └── sample-crash-logcat.txt
│
├── testng.xml
├── testng-browserstack.xml
├── pom.xml
├── .gitignore
└── README.md
```

### Runtime and Generated Directories

The following directories contain execution output and diagnostic evidence. They are generated or populated during testing:

- `logs/` – Logcat, crash, and ANR diagnostic files.
- `log/` – BrowserStack SDK logs and metrics.
- `screenshots/` – Captured application screenshots.
- `reports/` – Generated Allure reports.
- `target/` – Maven build output and test results.

### Architecture Components

- **DriverFactory:** Creates and manages local or cloud Appium driver sessions using ThreadLocal.
- **DeviceConfig:** Stores and validates device configuration details.
- **DeviceConfigProvider:** Loads configurable device details from environment variables.
- **DeviceDataProvider:** Filters connected Android devices for data-driven execution.
- **BaseTest:** Handles test setup, Android compatibility dialogs, and teardown.
- **Page Objects:** Encapsulate application locators and user interactions.
- **ScreenshotUtils:** Captures screenshots and stores them locally.
- **LogcatUtils:** Captures Android Logcat, detects application-specific fatal exceptions and ANR events, and generates separate diagnostic reports.
- **TestListener:** Handles test lifecycle events and attaches screenshots, Logcat, device information, crash reports, and ANR reports to Allure.
- **TestNG:** Controls test suite execution.
- **BrowserStack Integration:** Creates remote Android sessions using BrowserStack App Automate and configurable cloud device capabilities.
- **Maven:** Manages dependencies and test execution.


## Prerequisites

Ensure the following tools and dependencies are installed:

- Java JDK 21
- Apache Maven 3.9+
- Node.js and npm
- Appium 3
- Appium UiAutomator2 driver
- Android SDK and ADB
- Android device with USB debugging enabled
- Allure CLI (for generating and viewing reports)

### Verify the installations

```bash
java -version
mvn -version
node -v
npm -v
adb version
appium --version
appium driver list --installed
allure --version
```

### For BrowserStack cloud execution

- BrowserStack account with App Automate access.
- BrowserStack username and access key.
- Uploaded Android APK and BrowserStack app ID.

## Local Android Setup

### 1. Clone the repository
```
git clone https://github.com/nitishbr06/mobile-device-farm-automation.git
cd mobile-device-farm-automation
```
### 2. Install Appium and UiAutomator2

```bash
npm install -g appium
appium driver install uiautomator2
```

### 3. Start the Appium server

```bash
appium
```

Default Appium server URL:

```text
http://127.0.0.1:4723
```

### 4. Connect an Android device

Enable USB debugging and verify the device connection:

```bash
adb devices
```

### 5. Configure single-device execution

Open a new terminal in the project directory and configure:

```bash
export EXECUTION_MODE=local
export ANDROID_UDID="YOUR_DEVICE_UDID"
export ANDROID_DEVICE_NAME="YOUR_DEVICE_NAME"
export ANDROID_PLATFORM_VERSION="16"
export ANDROID_SYSTEM_PORT=8200
export APP_PATH="$PWD/apps/browserstack_android_sample-debug.apk"
export APPIUM_SERVER_URL="http://127.0.0.1:4723"
```

Replace the device UDID, device name, and Android version with your connected device details.

| Environment Variable | Purpose | Default |
|---|---|---|
| ANDROID_DEVICE_NAME | Android device name | Android Device |
| ANDROID_UDID | Connected device UDID | Required |
| ANDROID_PLATFORM_VERSION | Android OS version | Empty |
| ANDROID_SYSTEM_PORT | UiAutomator2 system port | 8200 |
| APPIUM_SERVER_URL | Appium server endpoint | http://127.0.0.1:4723 |
| APP_PATH | Android APK location | Configure before execution |

### 6. Execute mobile tests

```bash
mvn clean test
```

Maven Surefire executes the TestNG suite defined in `testng.xml`.

### Multi-device configuration

The framework also supports loading multiple device configurations through environment variables.

```bash
export ANDROID_DEVICE_NAMES="Samsung Galaxy A06,Google Pixel 8"
export ANDROID_UDIDS="DEVICE_UDID_1,DEVICE_UDID_2"
export ANDROID_SYSTEM_PORTS="8200,8201"
export ANDROID_PLATFORM_VERSION="16"
export APPIUM_SERVER_URL="http://127.0.0.1:4723"
```

Each device must have a unique UDID and UiAutomator2 system port. The framework validates these configurations before execution.

**Note:** Multi-device configuration and connected-device filtering are implemented. Parallel execution across multiple physical devices remains pending practical validation.

## BrowserStack Cloud Execution

The framework supports Android cloud-device execution through BrowserStack App Automate.

### 1. Configure BrowserStack credentials

Set the following environment variables:

```bash
export BROWSERSTACK_USERNAME="your_browserstack_username"
export BROWSERSTACK_ACCESS_KEY="your_browserstack_access_key"
export BROWSERSTACK_APP_ID="bs://your_uploaded_app_id"
```

Upload the Android APK to BrowserStack App Automate and use the returned app ID.

### 2. Configure the cloud device

Optional environment variables:

```bash
export BS_DEVICE_NAME="Google Pixel 8"
export BS_OS_VERSION="14.0"
export EXECUTION_MODE="browserstack"
```

Defaults:
- Device: Google Pixel 8
- OS version: 14.0
- Project: Mobile Device Farm Automation
- Build: Mobile Automation Build

BrowserStack debug and network logs are enabled through `bstack:options`.

### 3. Execute BrowserStack tests

```bash
mvn -Dsurefire.suiteXmlFiles=testng-browserstack.xml -Dexecution.mode=browserstack clean test
```

The BrowserStack TestNG suite executes the configured cloud test scenarios.

### 4. Verified execution

- Cloud execution verified on Google Pixel 8.
- Android OS version: 14.0.
- Two HomePage test scenarios passed.
- BrowserStack session information and screenshots integrated into Allure reporting.

## Allure Reporting

The framework generates Allure results during test execution.

### Generate the HTML report

```bash
allure generate target/allure-results --clean -o reports/allure-report
```

### Open the report

```bash
allure open reports/allure-report
```

### Reporting capabilities

The Allure report provides:

- Test execution status and duration.
- Device name, UDID, platform, and Android version.
- Screenshots captured during successful and failed UI tests.
- Android Logcat attachments on test failures.
- Application-specific crash detection using AndroidRuntime logs.
- Application-specific ANR detection using ActivityManager logs.
- Separate crash and ANR diagnostic reports when matching events are detected.
- Synthetic crash and ANR detection test results.
- Crash extraction validated using real-device crash evidence.
- BrowserStack cloud device information and session details where available.
- Screenshots captured from remote BrowserStack devices and attached to Allure reports.

### Diagnostic validation

- Live Logcat capture on test failure was verified using an intentionally failed diagnostic test.
- Crash detection was validated using synthetic Logcat data and real-device crash evidence.
- ANR detection was validated using synthetic Logcat data. Real-device ANR validation is not yet completed.
- Crash and ANR diagnostic tests are included in the main TestNG suite.


## Test Execution and Validation

### Verified Local Execution Environment

| Component | Verified Configuration |
|---|---|
| Device | Samsung Galaxy A06 (SM-A066B) |
| Operating System | Android 16 |
| Automation Server | Appium 3.6.0 |
| Automation Driver | UiAutomator2 8.2.2 |
| Java | 21 |
| Test Framework | TestNG |

### Verified BrowserStack Cloud Execution Environment

| Component | Verified Configuration |
|---|---|
| Cloud Platform | BrowserStack App Automate |
| Device | Google Pixel 8 |
| Operating System | Android 14.0 |
| Automation Driver | UiAutomator2 |
| Test Framework | TestNG |
| Execution Mode | BrowserStack Remote |
| Test Class | HomePageTest |
| Test Scenarios | 2 |
| Test Result | 2 Passed, 0 Failed |

### Automated Validation Coverage

The following table describes the framework's validated capabilities. These rows represent validation areas and evidence, not separate TestNG test-method counts.

| Validation Area | Verified Capability |
|---|---|
| Device configuration | Device configuration validation |
| Device configuration | Unique device UDID validation |
| Device configuration | Unique system port validation |
| Device discovery | Connected-device filtering |
| Device execution | Device-specific Appium execution |
| Home page | Home page and Hello World text verification |
| Home page | Toolbar visibility |
| UI interaction | Floating Action Button interaction |
| UI interaction | Snackbar visibility and exact message validation |
| Crash diagnostics | Application-specific fatal exception detection |
| Crash diagnostics | Unrelated application crash filtering |
| Crash diagnostics | Synthetic crash report generation |
| Crash diagnostics | Real-device crash evidence extraction |
| Crash diagnostics | Real-device crash report generation and Allure attachment |
| ANR diagnostics | Application-specific ANR detection |
| ANR diagnostics | Unrelated application ANR filtering |
| ANR diagnostics | Synthetic ANR report generation and Allure attachment |
| Test evidence | Automatic screenshot capture |
| Test evidence | Screenshot attachment in Allure |
| Test evidence | Device information in Allure |
| Test diagnostics | Logcat extraction and attachment |
| Test diagnostics | Device-specific Logcat filenames |

### Local Execution Evidence

The latest full TestNG execution successfully verified:

- Appium session creation and teardown.
- Android application launch and compatibility dialog handling.
- Device configuration validation and connected-device filtering.
- Device-specific execution on Samsung Galaxy A06.
- Home page, toolbar, Hello World text, and UI element verification.
- Floating Action Button interaction and exact snackbar message assertion.
- Automatic screenshot capture.
- Synthetic application crash detection and unrelated application filtering.
- Synthetic crash report generation and Allure attachment.
- Synthetic application ANR detection and unrelated application filtering.
- Synthetic ANR report generation and Allure attachment.
- Controlled real-device application crash using ADB.
- Real-device Logcat crash evidence extraction.
- Real-device crash report generation and Allure attachment.
- Device information and diagnostic attachments in Allure.

### BrowserStack Execution Evidence

The BrowserStack cloud execution successfully verified:

- Remote Appium session creation and teardown.
- Android application installation and launch using the uploaded APK.
- Home page and Hello World text verification.
- Toolbar visibility verification.
- Floating Action Button interaction.
- Exact snackbar message validation.
- Screenshot capture from the remote device.
- Device information attached to Allure.
- Successful execution of both HomePageTest scenarios.

### Execution Baselines

**Local execution baseline:** 13 TestNG tests passed, 0 failures, 0 errors, and 0 skipped (15 December 2026).

**BrowserStack execution baseline:** 2 tests passed, 0 failures, 0 errors, and 0 skipped.

**Live Logcat failure-capture validation:** Verified separately using an intentionally failed diagnostic test. Android Logcat and screenshot attachments were successfully captured in Allure. This diagnostic test is not included in the 13-test baseline.

**Real-device crash validation:** Verified using controlled ADB crash evidence on Samsung Galaxy A06.

**Real-device ANR validation:** Pending. Current ANR validation uses synthetic Logcat data.

## Application Screenshot

The following screenshot shows the sample Android application used for local automation validation.

![Android Application](docs/assets/initial-app-screen.png)

## Project Roadmap

### Completed

- [x] Java 21 and Maven project setup.
- [x] Appium 3 and UiAutomator2 integration.
- [x] TestNG integration and test lifecycle management.
- [x] Page Object Model implementation.
- [x] ThreadLocal-based Appium driver management.
- [x] Local Android device execution.
- [x] Device configuration validation and connected-device filtering.
- [x] Device-specific execution configuration.
- [x] Automatic screenshot capture and Allure attachment.
- [x] Allure reporting with device information.
- [x] Android Logcat collection on test failure.
- [x] Device-specific Logcat filenames.
- [x] Application-specific fatal exception detection.
- [x] Crash report generation and Allure attachment.
- [x] Controlled real-device application crash validation.
- [x] Synthetic application ANR detection and report generation.
- [x] BrowserStack cloud device execution.
- [x] BrowserStack remote screenshot capture and Allure integration.

### Planned

- [ ] Verified parallel execution across multiple physical devices.
- [ ] Multi-device and Android OS version execution matrix.
- [ ] Mobile permission handling scenarios.
- [ ] Keyboard and orientation testing.
- [ ] Network condition testing.
- [ ] Native crash detection.
- [ ] Real-device ANR injection and validation.
- [ ] Advanced failure classification and diagnostics.
- [ ] GitHub Actions CI/CD integration.

---

## Author

**Nitish Bharadwaj R.**

Senior QA Engineer | Mobile Automation | API Testing | AI Quality Engineering

[GitHub](https://github.com/nitishbr06)

[LinkedIn](https://www.linkedin.com/in/nitish-bharadwaj-r-816b1253)

---

*This project is actively under development. Features are marked according to their implementation and verification status.*