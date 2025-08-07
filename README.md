# AppiumGeneralStoreUITest

This project contains UI automation tests for the General Store Android application using Appium and TestNG. It covers hybrid app testing with native and WebView contexts, including product selection, cart management, and WebView interactions.

## Project Structure

```
AppiumGeneralStoreUITest/
├── README.md
├── .gitignore
├── src/
│ └── test/
│ ├── java/
│ │ └── com/
│ │ └── boratest/
│ │ └── AppiumGeneralStoreUITest/
│ │ ├── BaseTest.java
│ │ ├── GeneralStoreTest.java
│ │ └── HybridTest.java
│ └── resources/
│ ├── testng.xml
│ └── General-store.apk
```

- **BaseTest.java** — Sets up Appium driver and environment for tests, includes utility methods like `scrollToElement`.
- **GeneralStoreTest.java** — Contains native app UI tests including dropdown selection, toast message verification.
- **HybridTest.java** — Implements hybrid app test combining native and WebView context interactions.
- **General-store.apk** — The General Store Android application APK used in tests.
- **testng.xml** — TestNG suite configuration file to run multiple test classes.

## Prerequisites
- Java 24 or higher installed
- Appium installed and running on your machine
- Android SDK with emulator or physical device connected
- Eclipse IDE with TestNG plugin installed
- TestNG library added to the project (via Maven or manual inclusion)

## How to Run
1. Start the Appium server manually or ensure it runs before tests start.
2. Connect your Android device or launch an emulator with proper capabilities.
3. In Eclipse, right-click the `testng.xml` file located in `src/test/resources` → **Run As → TestNG Suite**
4. Monitor test execution and results in Eclipse console and TestNG views.

## Logging
All tests use SLF4J for detailed logging of actions, verifications, and context switches for easier debugging and traceability.

