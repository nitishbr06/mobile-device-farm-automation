# Mobile Device Farm Automation Framework

A Java-based Android mobile automation framework built with **Java 21, Appium 3, TestNG, Maven, and BrowserStack**. It supports automated testing across local physical Android devices and cloud-based device infrastructure.

The framework provides configurable device management, parallel multi-device execution, reusable Page Object Model architecture, runtime permission testing, keyboard interaction testing, automated screenshots, Allure reporting, and Android crash/ANR diagnostics.

It also integrates GitHub Actions for continuous integration and provides device-wise execution summaries.

## Project Status

| Capability | Status |
|---|---|
| Local Android execution | Verified |
| BrowserStack App Automate | Verified |
| Android 13, 14, 15 cloud device matrix | Verified |
| Parallel multi-device execution | Verified |
| Unified local/cloud execution targets | Implemented |
| Runtime permission testing | 9/9 passed |
| Keyboard interaction testing | 9/9 passed |
| Screenshot capture | Implemented |
| Allure reporting | Implemented |
| Android Logcat collection | Implemented |
| Physical-device crash detection | Verified |
| ANR detection | Validated with synthetic Logcat data |
| Automated test execution summary | Implemented |
| GitHub Actions CI/CD | Verified |

**Latest dedicated advanced-testing results:**
- Runtime permission suite: 9 passed, 0 failed.
- Keyboard interaction suite: 9 passed, 0 failed.

These are separate test suites and are not included in the previously recorded 27-test framework baseline.

## Key Features

### Mobile Automation
- Android automation using Appium 3 and UiAutomator2.
- Local physical Android device execution.
- BrowserStack App Automate cloud execution.
- Configurable Android device and OS compatibility matrix.
- Unified execution target model for local and cloud devices.
- Data-driven TestNG execution.
- ThreadLocal-based Appium driver management.
- Page Object Model architecture.

### Advanced Android Testing
- Runtime camera permission handling.
- Runtime microphone permission handling.
- Runtime location permission handling.
- Permission grant, denial, and recovery scenarios.
- Keyboard opening and dismissal validation.
- Text entry, special characters, numbers, and long text.
- Switching between input fields.
- Keyboard Next and Done actions.
- Android Back button keyboard dismissal.
- Submit action and keyboard dismissal validation.

### Diagnostics and Reporting
- Automated screenshot capture.
- Allure report generation.
- Device-specific execution information.
- Android Logcat collection.
- Application-specific crash detection.
- ANR event detection and diagnostic attachments.
- Python-based device-wise execution summary.
- Maven-integrated test execution and reporting.

### Infrastructure
- Parallel execution across multiple BrowserStack devices.
- Duplicate device/OS configuration validation.
- GitHub Actions CI/CD integration.
- Reproducible Android test application source.

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 21 | Programming language |
| Appium 3.6.0 | Mobile automation server |
| Appium Java Client 10.0.0 | Appium Java bindings |
| UiAutomator2 8.2.2 | Android automation driver |
| Selenium | WebDriver infrastructure |
| TestNG 7.11.0 | Test execution and data providers |
| Maven 3.9+ | Build and dependency management |
| BrowserStack App Automate | Cloud device execution |
| Allure 2.29.1 | Test reporting |
| Python 3 | Execution summary generation |
| Kotlin | Permission test application |
| Android SDK | Android platform and device tools |
| GitHub Actions | CI/CD automation |

## Project Architecture

```text
mobile-device-farm-automation/
│
├── .github/
│   └── workflows/
│       └── e2e.yml
│
├── apps/
│   ├── browserstack_android_sample-debug.apk
│   └── permission-test-app-debug.apk
│
├── permission-test-app/
│   ├── app/
│   │   ├── build.gradle.kts
│   │   └── src/main/
│   │       ├── AndroidManifest.xml
│   │       └── java/com/mobilefarm/permissiontest/
│   │           └── MainActivity.kt
│   ├── gradle/
│   │   └── wrapper/
│   ├── gradlew
│   ├── build.gradle.kts
│   └── settings.gradle.kts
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
│               ├── DeviceAwareHomePageTest.java
│               ├── HomePageTest.java
│               ├── LogcatUtilsTest.java
│               ├── RuntimePermissionTest.java
│               └── KeyboardInteractionTest.java
│
├── src/test/resources/
│   └── testng-keyboard.xml
│
├── testng.xml
├── testng-browserstack.xml
├── testng-permissions.xml
├── pom.xml
├── print-test-summary.py
├── .gitignore
├── .gitattributes
└── README.md
```

*The tree shows the principal project components. Generated reports, screenshots, logs, and build output are not included.*

## Architecture Components

| Component | Responsibility |
|---|---|
| `DriverFactory` | Initializes local and BrowserStack Appium sessions |
| `ExecutionTarget` | Represents local and cloud execution targets |
| `DeviceConfig` | Stores local Android device configuration |
| `DeviceConfigProvider` | Loads and validates execution configuration |
| `BaseTest` | Handles target-aware setup and teardown |
| `HomePage` | Encapsulates application interactions |
| `TestListener` | Captures screenshots and diagnostic attachments |
| `ScreenshotUtils` | Captures test execution screenshots |
| `LogcatUtils` | Collects and analyzes Android Logcat |
| TestNG | Manages test suites and parallel execution |
| Python summary script | Generates device-wise execution summaries |
| Maven | Manages dependencies and test execution |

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

You also need either:
- A physical Android device with USB debugging enabled.
- A BrowserStack App Automate account.

### Install Appium and UiAutomator2

```bash
npm install -g appium
appium driver install uiautomator2
```

Verify the installation:

```bash
java -version
mvn -version
appium --version
appium driver list --installed
adb version
python3 --version
allure --version
```

## Getting Started

### 1. Clone the Repository

```bash
git clone https://github.com/nitishbr06/mobile-device-farm-automation.git
cd mobile-device-farm-automation
```

### 2. Configure the Sample Application

The default sample application is included in:

```text
apps/browserstack_android_sample-debug.apk
```

Configure its path:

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

Enable Developer Options and USB Debugging.

Verify the connected device:

```bash
adb devices
```

The device should appear with the status `device`.

### 2. Configure Environment Variables

```bash
export ANDROID_DEVICE_NAMES="Samsung Galaxy A06"
export ANDROID_UDIDS="<ANDROID_DEVICE_UDID>"
export ANDROID_SYSTEM_PORTS="8200"
export ANDROID_PLATFORM_VERSION="17"
export APP_PATH="$PWD/apps/browserstack_android_sample-debug.apk"
export EXECUTION_MODE="local"
```

Replace `<ANDROID_DEVICE_UDID>` with the device identifier returned by `adb devices`.

For multiple local devices, configure matching device names, UDIDs, and unique Appium system ports according to the device configuration provider.

### 3. Run the Main Test Suite

```bash
mvn clean verify
```

## BrowserStack Cloud Execution

The framework supports cloud execution through BrowserStack App Automate.

### 1. Configure Credentials

```bash
export BROWSERSTACK_USERNAME="<YOUR_BROWSERSTACK_USERNAME>"
export BROWSERSTACK_ACCESS_KEY="<YOUR_BROWSERSTACK_ACCESS_KEY>"
export BROWSERSTACK_APP_ID="<YOUR_BROWSERSTACK_APP_ID>"
```

Never commit BrowserStack credentials or access keys to source control.

### 2. Configure a Single Device

```bash
export BS_DEVICE_NAME="Google Pixel 8"
export BS_OS_VERSION="14.0"
export EXECUTION_MODE="browserstack"
```

### 3. Configure a Multi-Device Android Matrix

The framework supports multiple BrowserStack execution targets.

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

Device names and OS versions are paired by their positions in the comma-separated lists.

The framework validates duplicate BrowserStack device/OS combinations before execution.

### 4. Execute the Cloud Test Suite

```bash
mvn clean verify -Dsurefire.suiteXmlFiles=testng-browserstack.xml
```

The framework creates remote Appium sessions, distributes data-driven tests across configured targets, collects execution evidence, and closes sessions after execution.

## Advanced Android Testing

The project includes a separate Android application designed to validate runtime permissions and keyboard behavior.

### Permission Test Application

Source:

```text
permission-test-app/
```

APK:

```text
apps/permission-test-app-debug.apk
```

The application provides controls for:
- Camera permission.
- Microphone permission.
- Location permission.
- Two keyboard input fields.
- Keyboard Next and Done actions.
- Text submission.

The application source is included so the test application can be rebuilt independently.

### Rebuild the Permission Test Application

```bash
cd permission-test-app
./gradlew assembleDebug
```

Copy the generated APK into the framework:

```bash
cp app/build/outputs/apk/debug/app-debug.apk \
  ../apps/permission-test-app-debug.apk
```

Return to the framework root:

```bash
cd ..
```

### Select the Permission Application

The framework supports an application profile through `APP_PROFILE`.

```bash
export APP_PROFILE="permissions"
```

When this profile is selected, `DriverFactory` uses:

```text
apps/permission-test-app-debug.apk
```

The default `sample` profile continues to use the configured `APP_PATH`.

### Runtime Permission Test Suite

Test class:

```text
src/test/java/com/mobilefarm/tests/RuntimePermissionTest.java
```

TestNG suite:

```text
testng-permissions.xml
```

Run the permission tests:

```bash
APP_PROFILE=permissions mvn test \
  -Dsurefire.suiteXmlFiles=testng-permissions.xml
```

Scenarios covered:

1. Camera permission grant.
2. Camera permission denial.
3. Camera permission recovery.
4. Location permission grant.
5. Location permission denial.
6. Location permission recovery.
7. Microphone permission grant.
8. Microphone permission denial.
9. Microphone permission recovery.

**Latest verified result: 9 passed, 0 failed.**

### Keyboard Interaction Test Suite

Test class:

```text
src/test/java/com/mobilefarm/tests/KeyboardInteractionTest.java
```

TestNG suite:

```text
src/test/resources/testng-keyboard.xml
```

Run the keyboard tests:

```bash
APP_PROFILE=permissions mvn test \
  -Dsurefire.suiteXmlFiles=src/test/resources/testng-keyboard.xml
```

Scenarios covered:

1. Verify keyboard opens on input focus.
2. Verify text entry.
3. Verify special characters and numbers.
4. Verify long text input.
5. Verify switching between input fields.
6. Verify keyboard Next action.
7. Verify keyboard Done action.
8. Verify keyboard dismissal on Submit.
9. Verify Back button dismisses the keyboard.

**Latest verified result: 9 passed, 0 failed.**

## Test Execution and Validation

The project uses separate TestNG suites to keep the main framework tests and advanced Android tests independently executable.

| TestNG suite | Purpose |
|---|---|
| `testng.xml` | Main framework and device execution tests |
| `testng-browserstack.xml` | BrowserStack execution |
| `testng-permissions.xml` | Runtime permission tests |
| `src/test/resources/testng-keyboard.xml` | Keyboard interaction tests |

### Run the Main Test Suite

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

The Python summary script reads Maven Surefire XML results and generates an overall execution summary with device-wise coverage.

It is integrated into Maven's `verify` lifecycle.

Run manually:

```bash
python3 print-test-summary.py
```

### Verified Execution Results

The following results represent separate verified executions, not a single combined test run.

| Execution | Passed | Failed | Errors | Skipped |
|---|---:|---:|---:|---:|
| Main framework baseline | 27 | 0 | 0 | 0 |
| Runtime permission suite | 9 | 0 | 0 | 0 |
| Keyboard interaction suite | 9 | 0 | 0 | 0 |

Local advanced testing was verified on a Samsung Galaxy A06 (SM-A066B), Android 17.

The main cloud device matrix was verified across four BrowserStack devices running Android 13, 14, and 15.

## Parallel Execution

Parallel execution is implemented using TestNG data providers and ThreadLocal Appium driver management.

The framework supports:

- Multiple configured execution targets.
- Independent Appium sessions.
- Local and BrowserStack target identification.
- Parallel cloud-device execution.
- Device-specific execution information.
- Session teardown after test execution.
- Duplicate device/OS configuration validation.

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
allure generate target/allure-results \
  --clean \
  -o reports/allure-report
```

### Open the Report

```bash
allure open reports/allure-report
```

Generated results:

```text
target/allure-results/
```

Generated HTML reports:

```text
reports/allure-report/
```

### Published Allure Report

[View Mobile Device Farm Automation Allure Report](https://nitishbr06.github.io/mobile-device-farm-automation/)

## Android Diagnostics

### Logcat Collection

The framework collects Android Logcat output to help investigate application failures.

Device-specific log files help distinguish diagnostic output from parallel test sessions.

### Application Crash Detection

`LogcatUtils` identifies application-specific fatal exceptions and generates diagnostic evidence.

Real-device crash detection has been verified on the Samsung Galaxy A06.

### ANR Detection

The framework identifies Android Application Not Responding events and generates diagnostic reports.

ANR detection and report generation have been validated using synthetic Logcat data. Real-device ANR validation remains pending.

### Screenshots

Screenshots are captured during test execution and attached to Allure reports where applicable.

## CI/CD Integration

The project uses GitHub Actions for automated build and test execution.

Workflow:

```text
.github/workflows/e2e.yml
```

The GitHub Actions workflow has been successfully verified.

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
| Screenshot capture | Implemented |
| Allure reporting | Implemented |
| Logcat collection | Implemented |
| Physical-device crash detection | Verified |
| Synthetic ANR validation | Verified |
| Automated test summary | Implemented |
| GitHub Actions CI/CD | Verified |
| Runtime permission testing | Verified |
| Keyboard interaction testing | Verified |
| Real-device ANR validation | Planned |
| Portrait/landscape orientation testing | Planned |
| App background/foreground lifecycle testing | Planned |
| Network-condition testing | Planned |
| Further Android device/OS expansion | Planned |

## Future Enhancements

- Validate portrait and landscape orientation changes.
- Test application background and foreground lifecycle behavior.
- Introduce network-condition testing.
- Validate ANR detection on a physical Android device.
- Expand Android device and OS compatibility coverage.
- Enhance execution analytics and device-wise reporting.

## Author

**Nitish Bharadwaj R.**

Senior QA Engineer | Web Automation | Mobile Automation | API Testing | AI Voice & Chatbot Evaluation

GitHub: https://github.com/nitishbr06

---

*This project demonstrates a modular approach to Android mobile automation across local physical devices and cloud-based device infrastructure, including parallel execution, advanced Android interaction testing, diagnostic reporting, and CI/CD integration.*
