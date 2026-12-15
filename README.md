# Mobile Device Farm Automation Framework

A scalable mobile test automation framework built using **Java, Appium, TestNG, Maven, and BrowserStack** to automate Android application testing across local devices and cloud-based device infrastructure.

The framework is designed to support reliable mobile test execution, reusable Page Object Model (POM) architecture, automated screenshots, test reporting, and future parallel execution across multiple devices.


## Project Status

- Local Android automation: Implemented and verified on Samsung Galaxy A06 (SM-A066B), Android 16.
- Appium integration: Verified with Appium 3 and UiAutomator2.
- TestNG execution: Verified with 11 passing automated tests.
- Device configuration and connected-device filtering: Implemented and verified.
- Automatic screenshot capture: Verified.
- Android Logcat capture on test failure: Implemented.
- Application-specific crash detection: Implemented and validated using synthetic Logcat data and a controlled real-device crash.
- Application-specific ANR detection: Implemented and validated using synthetic Logcat data.
- Crash and ANR report generation with Allure attachments: Verified using synthetic data; real-device crash report attachment also verified.
- Allure reporting: Generated and verified.
- BrowserStack cloud execution: Implemented and verified on Google Pixel 8, Android 14.0.
- BrowserStack screenshot capture and device information in Allure: Verified.
- BrowserStack test execution through a dedicated TestNG suite: Verified.
- Parallel multi-device execution: Planned and not yet verified.
- CI/CD integration: Planned.



## Key Highlights

- Java-based mobile automation framework.
- Appium 3 with UiAutomator2.
- TestNG test execution and lifecycle management.
- Page Object Model (POM).
- Maven dependency and build management.
- ThreadLocal-based Appium driver management.
- Configurable device execution using device name, UDID, and system port.
- Connected-device filtering for device-aware execution.
- Android Logcat capture on test failure.
- Application-specific crash detection using AndroidRuntime logs.
- Application-specific ANR detection using ActivityManager logs.
- Separate crash and ANR report generation.
- Allure reporting with screenshots, device information, Logcat, crash reports, and ANR reports.
- Local Android device execution.
- BrowserStack cloud execution using configurable device and OS capabilities.
- Separate TestNG suites for local and BrowserStack execution.
- Cloud device screenshots and execution metadata attached to Allure reports.
- Real-device Android application crash detection and diagnostic report generation.


## Technology Stack

| Technology | Purpose |
|---|---|
| Java 21 | Programming language |
| Appium 3 | Mobile automation |
| UiAutomator2 | Android automation driver |
| TestNG | Test execution and assertions |
| Maven | Build and dependency management |
| Selenium | Mobile element interactions and waits |
| Allure | Test reporting |
| BrowserStack | Cloud device testing integration |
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
├── logs/
│   ├── anr/
│   ├── crashes/
│   ├── logcat/
│   └── real-device/
│       └── samsung-app-crash-logcat.txt
│
├── screenshots/
│
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/
│   │           └── mobilefarm/
│   │               ├── base/
│   │               │   └── DriverFactory.java
│   │               │
│   │               ├── config/
│   │               │   ├── DeviceConfig.java
│   │               │   └── DeviceConfigProvider.java
│   │               │
│   │               ├── pages/
│   │               │   └── HomePage.java
│   │               │
│   │               └── utils/
│   │                   ├── ScreenshotUtils.java
│   │                   └── LogcatUtils.java
│   │
│   └── test/
│       ├── java/
│       │   └── com/
│       │       └── mobilefarm/
│       │           ├── listeners/
│       │           │   └── TestListener.java
│       │           │
│       │           ├── tests/
│       │           │   ├── BaseTest.java
│       │           │   ├── DeviceConfigProviderTest.java
│       │           │   ├── DeviceExecutionTest.java
│       │           │   ├── DeviceAwareHomePageTest.java
│       │           │   ├── HomePageTest.java
│       │           │   └── LogcatUtilsTest.java
│       │           │
│       │           └── utils/
│       │               └── DeviceDataProvider.java
│       │
│       └── resources/
│           ├── config/
│           ├── testdata/
│           │   ├── sample-anr-logcat.txt
│           │   └── sample-crash-logcat.txt
│           │
│           └── testng.xml
│
├── .gitignore
├── pom.xml
└── README.md


```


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

Ensure the following tools are installed:

- Java JDK 21
- Apache Maven 3.9+
- Node.js and npm
- Appium 3
- Appium UiAutomator2 driver
- Android SDK and ADB
- Android device with USB debugging enabled
- Allure CLI (for generating and viewing reports)

For BrowserStack cloud execution:
- BrowserStack account with App Automate access.
- BrowserStack username and access key.
- Uploaded Android APK and BrowserStack app ID.

## Local Android Setup

### 1. Clone the repository

```bash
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

The default server URL is:

```text
http://127.0.0.1:4723
```

### 4. Connect an Android device

Enable USB debugging and verify the device connection:

```bash
adb devices
```

### 5. Configure environment variables

Open a new terminal in the project directory and configure:

```bash
export EXECUTION_MODE=local
export ANDROID_UDID=YOUR_DEVICE_UDID
export ANDROID_DEVICE_NAME="YOUR_DEVICE_NAME"
export APP_PATH="$PWD/apps/browserstack_android_sample-debug.apk"
export APPIUM_SERVER_URL=http://127.0.0.1:4723
```

Replace the device UDID and device name with your connected Android device details.

### 6. Execute mobile tests

```bash
mvn clean test
```

Maven Surefire executes the TestNG suite defined in `testng.xml`.

## BrowserStack Cloud Execution

The framework supports remote Android application testing using BrowserStack App Automate.

### 1. Configure BrowserStack Credentials

Set the BrowserStack credentials as environment variables:

```bash
export BROWSERSTACK_USERNAME="your_username"
export BROWSERSTACK_ACCESS_KEY="your_access_key"
```

### 2. Upload the Android APK

Upload the Android application APK through the BrowserStack App Automate upload API.

After a successful upload, BrowserStack returns an application ID.

Set the application ID:

```bash
export BROWSERSTACK_APP_ID="bs://your_app_id"
```

### 3. Configure Cloud Device

Configure the execution mode and target cloud device:

```bash
export EXECUTION_MODE=browserstack
export BS_DEVICE_NAME="Google Pixel 8"
export BS_OS_VERSION="14.0"
```

### 4. Execute BrowserStack Tests

Run the dedicated BrowserStack TestNG suite:

```bash
mvn -Dsurefire.suiteXmlFiles=testng-browserstack.xml \
-Dexecution.mode=browserstack clean test
```

The dedicated suite executes the `HomePageTest` scenarios on the configured BrowserStack device.

### 5. View Execution Results

BrowserStack provides remote session information and execution evidence through its App Automate dashboard.

Allure results include screenshots and available device information from the cloud execution.

## Allure Reporting

The framework generates Allure results during test execution.

Generate the HTML report:

```bash
allure generate target/allure-results --clean -o reports/allure-report
```

Open the report:

```bash
allure open reports/allure-report
```


The Allure report provides detailed test execution results and diagnostic attachments.

**Available reporting capabilities:**
- Test execution status and duration.
- Device name, UDID, platform, and Android version.
- Screenshots captured during successful and failed UI tests.
- Android Logcat attachments on test failures.
- Separate application crash reports when matching fatal exceptions are detected.
- Separate application ANR reports when matching ActivityManager ANR events are detected.
- Synthetic crash and ANR detection test results.
- Crash and ANR report attachments in Allure.
- BrowserStack cloud device name, platform, Android version, and session information where available.
- Screenshots captured from remote BrowserStack devices and attached to Allure reports.

The crash-detection tests are included in the main TestNG suite, making them part of regular Maven test execution.


## Test Execution and Validation

### Verified Local Execution Environment

| Component | Verified Configuration |
|---|---|
| Device | Samsung SM-A066B |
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

### Current Automated Test Coverage

| Test Scenario | Validation |
|---|---|
| Device configuration validation | Passed |
| Unique device UDID validation | Passed |
| Unique system port validation | Passed |
| Connected-device filtering | Passed |
| Device-specific Appium execution | Passed |
| Home page verification | Passed |
| Hello World text validation | Passed |
| Toolbar visibility | Passed |
| Floating Action Button interaction | Passed |
| Snackbar visibility and exact message validation | Passed |
| Application fatal exception detection | Passed |
| Unrelated application crash filtering | Passed |
| Synthetic crash report generation | Passed |
| Real-device crash detection using Samsung Galaxy A06 | Passed |
| Real-device crash report generation | Passed |
| Real-device crash report attachment in Allure | Verified |
| Automatic screenshot capture | Verified |
| Android Logcat extraction | Verified |
| Crash report attachment in Allure | Verified |
| Screenshot attachment in Allure | Verified |
| Device information in Allure | Verified |
| Application-specific ANR detection | Passed |
| Unrelated application ANR filtering | Passed |
| Synthetic ANR report generation | Passed |
| ANR report attachment in Allure | Verified |


### Execution Evidence


The latest full TestNG execution successfully verified:

- Appium session creation and teardown.
- Android application launch and compatibility dialog handling.
- Device configuration validation and connected-device filtering.
- Device-specific execution on Samsung Galaxy A06.
- Home page, toolbar, Hello World text, and UI element verification.
- Floating Action Button interaction and exact snackbar message assertion.
- Automatic screenshot capture.
- Android Logcat collection and diagnostic attachment.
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

**BrowserStack execution baseline:** 2 tests passed, 0 failures, 0 errors, and 0 skipped.

**Verified environment:** Google Pixel 8, Android 14.0.

**Latest execution baseline:** 13 tests passed, 0 failures, 0 errors, and 0 skipped (15 December 2026).

**Live Logcat validation:** Successfully captured Android Logcat with device UDID and millisecond timestamp in the filename. Screenshot and Logcat attachments verified in Allure.

**Verified environment:** One physical Samsung Galaxy A06 (SM-A066B), Android 16.

Parallel multi-device execution and real-device ANR validation remain future validation goals. BrowserStack cloud execution has been successfully implemented and verified.
## Application Screenshot

The following screenshot shows the sample Android application used for local automation validation.

![Android Application](docs/assets/initial-app-screen.png)

## Project Roadmap

The framework will be extended with the following capabilities:

- [x] Java and Maven project setup
- [x] Appium driver initialization
- [x] TestNG integration
- [x] Page Object Model
- [x] Local Android device execution
- [x] Automatic screenshot capture
- [x] Allure reporting
- [x] Controlled real-device application crash validation
- [x] BrowserStack cloud device execution
- [x] BrowserStack remote screenshot capture and Allure integration
- [ ] Parallel execution across multiple devices
- [ ] Multi-device and Android OS version matrix
- [ ] Mobile permission handling scenarios
- [ ] Keyboard and orientation testing
- [ ] Network condition testing
- [x] Android Logcat collection on test failure
- [x] Application-specific fatal exception detection
- [x] Crash report generation and Allure attachment
- [x] Application-specific Android ANR detection
- [x] ANR report generation and Allure attachment
- [ ] Native crash detection
- [ ] Real-device ANR injection and validation
- [ ] Advanced failure classification and diagnostics
- [ ] GitHub Actions CI/CD integration

## Future Enhancements

Parallel multi-device execution, real-device ANR validation, native crash detection, and advanced failure classification remain planned enhancements.
## Author

**Nitish Bharadwaj R.**

Senior QA Engineer | Mobile Automation | API Testing | AI Quality Engineering

[GitHub](https://github.com/nitishbr06)

[LinkedIn](https://www.linkedin.com/in/nitish-bharadwaj-r-816b1253)

---

*This project is actively under development. Features are marked according to their implementation and verification status.*