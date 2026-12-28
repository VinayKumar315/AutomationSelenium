# Selenium Automation Framework

A Java-based test automation framework built using Selenium WebDriver, TestNG, Cucumber BDD, and Maven. This project demonstrates UI automation using the Page Object Model (POM), reusable utilities, externalized configuration, and automated test reporting.

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 21 | Programming language |
| Selenium WebDriver | Browser automation |
| TestNG | Test execution and assertions |
| Cucumber BDD | Behaviour-driven testing |
| Maven | Build and dependency management |
| PicoContainer | Dependency injection and shared test context |
| Git & GitHub | Version control |
| Chrome / Firefox / Safari / Edge / Brave | Browser execution |

## Framework Architecture

The framework follows the Page Object Model (POM), separating test scenarios, page interactions, browser management, and reusable utilities.

Main execution flow:

1. Test Runner starts the test execution.
2. Cucumber Hooks initialize the browser.
3. DriverFactory creates the WebDriver instance.
4. Step Definitions execute the required test steps.
5. Page Objects interact with web application elements.
6. LocatorReader retrieves selectors from the external locator file.
7. Assertions validate the expected application behaviour.
8. Hooks capture and attach screenshots when a Cucumber scenario fails.
9. Cucumber generates execution reports.

## Project Structure

```text
AutomationSelenium/
├── src/
│   └── test/
│       ├── java/com/vinay/automation/
│       │   ├── context/
│       │   │   └── TestContext.java
│       │   ├── driver/
│       │   │   └── DriverFactory.java
│       │   ├── hooks/
│       │   │   └── Hooks.java
│       │   ├── listeners/
│       │   │   └── TestListener.java
│       │   ├── pages/
│       │   │   ├── LoginPage.java
│       │   │   ├── ProductsPage.java
│       │   │   ├── CartPage.java
│       │   │   ├── CheckoutPage.java
│       │   │   ├── CheckoutOverviewPage.java
│       │   │   └── CheckoutCompletePage.java
│       │   ├── runner/
│       │   │   └── TestRunner.java
│       │   ├── stepdefinitions/
│       │   │   └── CheckoutStepDefinitions.java
│       │   ├── tests/
│       │   └── utils/
│       │       ├── ConfigReader.java
│       │       ├── LocatorReader.java
│       │       └── ScreenshotUtils.java
│       └── resources/
│           ├── features/
│           │   └── checkout.feature
│           ├── locators.properties
│           └── config.properties
├── pom.xml
├── mvnw
├── mvnw.cmd
└── README.md
