# Mobile Device Farm Automation Framework

A scalable mobile test automation framework built using **Java, Appium, TestNG, Maven, and BrowserStack** to automate Android application testing across local devices and cloud-based device infrastructure.

The framework is designed to support reliable mobile test execution, reusable Page Object Model (POM) architecture, automated screenshots, test reporting, and future parallel execution across multiple devices.

## Project Status

- Local Android automation: Implemented and verified on a Samsung SM-A066B running Android 16.
- Appium integration: Verified.
- TestNG execution: Verified.
- Automatic screenshot capture: Verified.
- Allure reporting: Generated and verified.
- BrowserStack cloud execution: Planned.
- Parallel device execution: Planned.
- CI/CD integration: Planned.

## Key Highlights

- Java-based mobile automation framework.
- Appium 3 with UiAutomator2.
- TestNG test execution and lifecycle management.
- Page Object Model (POM).
- Maven dependency and build management.
- ThreadLocal-based driver management.
- Automatic screenshots on test pass and failure.
- Allure test reporting and attachments.
- Local Android device execution.
- BrowserStack cloud execution architecture planned.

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
├── src/
│   ├── main/
│   │   └── java/com/mobilefarm/
│   │       ├── base/
│   │       │   └── DriverFactory.java
│   │       ├── pages/
│   │       │   └── HomePage.java
│   │       └── utils/
│   │           └── ScreenshotUtils.java
│   │
│   └── test/
│       └── java/com/mobilefarm/
│           ├── listeners/
│           │   └── TestListener.java
│           └── tests/
│               ├── BaseTest.java
│               └── HomePageTest.java
│
├── pom.xml
├── testng.xml
├── .gitignore
└── README.md
```

### Architecture Components

- **DriverFactory:** Creates and manages Appium driver sessions using ThreadLocal.
- **BaseTest:** Handles test setup, Android compatibility dialogs, and teardown.
- **Page Objects:** Encapsulate application locators and user interactions.
- **ScreenshotUtils:** Captures screenshots and stores them locally.
- **TestListener:** Handles test lifecycle events and attaches screenshots to Allure reports.
- **TestNG:** Controls test suite execution.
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

The report includes test execution status and screenshot attachments.

**Note:** Generated reports and execution artifacts are excluded from Git by `.gitignore`.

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

### Current Automated Test Coverage

| Test Scenario | Validation |
|---|---|
| Home page verification | Passed |
| Hello World text validation | Passed |
| Toolbar visibility | Passed |
| Floating Action Button interaction | Passed |
| Snackbar visibility and exact message validation | Passed |
| Automatic screenshot capture | Verified |
| Allure result generation | Verified |
| Screenshot attachment in Allure | Verified |

### Execution Evidence

The initial local execution successfully verified:

- Appium session creation.
- Android application launch.
- Android compatibility dialog handling.
- Home page element visibility.
- Expected application text.
- TestNG execution and teardown.
- Screenshot capture through the TestNG listener.
- Allure result and attachment generation.
- Floating Action Button interaction.
- Exact snackbar message assertion.

**Current baseline:** 2 automated tests passed on a physical Samsung Android device running Android 16, with zero failures, errors, or skipped tests.

The execution validates both application launch and interactive UI behavior, including exact snackbar message verification.

Additional device coverage, cloud execution, parallel execution, and advanced mobile scenarios are planned enhancements.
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
- [ ] BrowserStack cloud device execution
- [ ] Parallel execution across multiple devices
- [ ] Multi-device and Android OS version matrix
- [ ] Mobile permission handling scenarios
- [ ] Keyboard and orientation testing
- [ ] Network condition testing
- [ ] Application crash and device log collection
- [ ] Failure classification and diagnostics
- [ ] GitHub Actions CI/CD integration

## Future Enhancements

The long-term objective is to evolve this framework into a scalable mobile device farm automation solution supporting multiple Android devices, cloud execution, parallel test orchestration, centralized reporting, and failure diagnostics.

## Author

**Nitish Bharadwaj R.**

Senior QA Engineer | Mobile Automation | API Testing | AI Quality Engineering

[GitHub](https://github.com/nitishbr06)

[LinkedIn](https://www.linkedin.com/in/nitish-bharadwaj-r-816b1253)

---

*This project is actively under development. Features are marked according to their implementation and verification status.*