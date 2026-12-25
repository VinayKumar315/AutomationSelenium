# AutomationSelenium Project --- Engineering & Learning Documentation

**Project:** `automation-selenium`\
**Group:** `com.vinay.automation`\
**Version:** `1.0-SNAPSHOT`\
**Current milestone:** Selenium + TestNG checkout flow, Page Object
Model, externalized locators, and automatic screenshots on TestNG
failure\
**Next milestone:** Cucumber BDD integrated with TestNG

------------------------------------------------------------------------

## 1. Project purpose

This project is a practical beginner-to-intermediate web UI automation
framework. We are building it incrementally rather than copying a
complete framework, so that each engineering decision is understood and
can be explained in interviews.

The application under test is **SauceDemo**
(`https://www.saucedemo.com/`). The implemented end-to-end journey
covers:

1.  Login.
2.  Add a product to the cart.
3.  Verify cart contents and quantity.
4.  Enter checkout information.
5.  Verify the checkout overview and price calculations.
6.  Finish the order.
7.  Verify the order confirmation.

The framework is intended to be reusable. Page interactions live in page
classes, locator definitions live in a properties file, browser creation
is centralized, and failure screenshots are captured through a TestNG
listener.

## 2. Current environment

The environment details confirmed during the project work are:

  -----------------------------------------------------------------------
  Component                           Current setup
  ----------------------------------- -----------------------------------
  Operating system                    macOS, Apple Silicon (`aarch64`)

  Java                                JDK 21; observed runtime `21.0.5`

  Maven                               Maven Wrapper in the repository;
                                      global Maven 3.9.9 was also
                                      installed

  Selenium                            `4.52.0`

  Test framework                      TestNG `7.12.0`

  Build tool                          Maven

  Browser used for the completed      Chrome `158.0.8127.109`
  checkout test

  IDE                                 Eclipse 2022-09 was used earlier;
                                      its Java compiler compliance UI did
                                      not support Java 21
  -----------------------------------------------------------------------

> **IDE note:** Eclipse 2022-09 showed an old Java compiler compliance
> level (1.5) and did not offer Java 21 in its compiler dropdown. The
> project itself was configured for Java 21 and Maven builds were
> working. The recommended resolution was to use an Eclipse release that
> supports Java 21, then configure both the compiler compliance and JRE
> System Library consistently.

## 3. Key engineering decisions --- and why

### 3.1 Maven and Maven Wrapper

**Decision:** Use Maven to manage dependencies, compile the project, and
execute tests. Use `./mvnw` for project builds.

**Why:** - Dependencies and plugin versions are declared centrally in
`pom.xml`. - Builds can be repeated from the command line and CI
environments. - Maven Wrapper helps standardize the Maven version used
by the repository, even when another developer has not installed Maven
globally. - Maven lifecycle commands provide predictable compile and
test phases.

**Useful commands:**

``` bash
# Compile test sources and run the test lifecycle while skipping test execution
./mvnw -DskipTests test

# Run all tests
./mvnw test

# Run one specific TestNG class
./mvnw -Dtest=SauceDemoCheckoutTest test

# Clean generated build output and run tests
./mvnw clean test

# Clean and compile without executing tests
./mvnw clean -DskipTests test
```

**Important syntax lesson:** `-DskipTests` is a Maven property, not a
lifecycle goal. A lifecycle goal such as `test` must also be supplied.
The command `./mvnw -DskipTests=test` failed because no Maven goal was
provided.

### 3.2 Java 21

**Decision:** Keep the project on Java 21.

The project `pom.xml` was configured with:

``` xml
<properties>
    <maven.compiler.release>21</maven.compiler.release>
    <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
</properties>
```

**Why:** The project already uses JDK 21, and keeping the compiler
target aligned avoids building with a different Java language/API level
from the runtime.

Check the local Java installation with:

``` bash
java -version
javac -version
./mvnw -version
/usr/libexec/java_home -v 21
```

In Eclipse, verify both: - **Java Build Path → Libraries:**
`JRE System Library [JavaSE-21]` - **Java Compiler:** compliance level
21

A JDK 21 entry in Build Path alone does not guarantee that Eclipse's
compiler compliance setting is also 21.

### 3.3 Selenium WebDriver and DriverFactory

**Decision:** Centralize browser creation in `DriverFactory` rather than
creating drivers in individual test classes.

**Why:** - Browser configuration is maintained in one place. - Tests do
not need to know the details of ChromeDriver or other browser driver
setup. - Browser selection and headless settings can be controlled
through configuration. - It is easier to add or maintain browser options
consistently.

Selenium Manager is used for driver discovery/management. Therefore, a
manually hardcoded ChromeDriver executable path or a separate
WebDriverManager dependency is not required for the current setup.

Browsers discussed or present in the environment include Chrome, Safari,
and Brave. Firefox and Edge support were also identified as desired
additions. Do not assume every browser configuration has been fully
validated just because the framework can be extended for them.

### 3.4 Configuration externalization

**Decision:** Read browser and application settings from configuration
rather than hardcoding them in test methods.

The existing `BaseTest` loads properties through `ConfigReader` and
reads values such as:

-   `browser`
-   `baseUrl`
-   `headless`
-   `maximize`

**Why:** - Switching browser or base URL does not require editing test
code. - Environment-specific values can be maintained outside test
logic. - It keeps setup code easier to read and reuse.

### 3.5 Page Object Model (POM)

**Decision:** Keep page-specific locators and actions in page classes,
while test classes describe the user journey and assertions.

Page classes created or used in the current flow include:

-   `LoginPage`
-   `ProductsPage`
-   `CartPage`
-   `CheckoutPage`
-   `CheckoutOverviewPage`
-   `CheckoutCompletePage`

**Why:** - Tests are easier to read as business workflows. - Page
interaction details are not duplicated across tests. - A locator or page
interaction can be updated in one place. - Page objects can be reused
later from Cucumber step definitions.

Example of the separation:

-   `CheckoutPage` enters first name, last name, and postal code and
    clicks Continue.
-   `SauceDemoCheckoutTest` decides what customer data to use and
    asserts that the expected page and order values are displayed.

### 3.6 Externalized locators

**Decision:** Store locator definitions in
`src/test/resources/locators.properties` and retrieve them through
`LocatorReader`.

Examples used in the project include:

``` properties
login.username=id:user-name
login.password=id:password
login.button=id:login-button

products.page.title=className:title
products.backpack.addButton=css:[data-test='add-to-cart-sauce-labs-backpack']
products.cart.icon=className:shopping_cart_link
products.cart.badge=className:shopping_cart_badge

cart.page.title=className:title
cart.item.name=css:[data-test='inventory-item-name']
cart.item.quantity=css:[data-test='item-quantity']
cart.checkout.button=id:checkout

checkout.firstName=id:first-name
checkout.lastName=id:last-name
checkout.postalCode=id:postal-code
checkout.continueButton=id:continue
checkout.error=css:[data-test='error']

overview.page.title=className:title
overview.product.name=css:[data-test='inventory-item-name']
overview.product.price=css:[data-test='inventory-item-price']
overview.subtotal=className:summary_subtotal_label
overview.tax=className:summary_tax_label
overview.total=className:summary_total_label
overview.finishButton=id:finish

complete.page.title=className:complete-header
complete.page.message=className:complete-text
```

**Why:** - Locator changes are kept out of Java page classes. - A
readable key such as `checkout.continueButton` expresses intent. - The
locator strategy and selector can be updated centrally. - It reinforces
the distinction between a logical locator key and an HTML attribute. A
product key/name passed to a method is not necessarily an HTML `id` or
`name` attribute.

**Important maintenance rule:** The key used in Java must match the
properties key exactly. For example, `complete.page.message` is
different from the misspelled `complete.page.messsage`. A mismatch
causes `Locator not found for key` at runtime.

### 3.7 Explicit waits

**Decision:** Use `WebDriverWait` and `ExpectedConditions` around
important page interactions and element reads.

**Why:** Web pages load asynchronously. Waiting for an element to be
visible or clickable is more reliable than using fixed `Thread.sleep()`
delays.

A shared wait utility in a separate `utils` package was identified as a
desired refactoring so that page classes do not repeatedly construct
their own waits. This is a **planned improvement**, not something to
mark as completed unless it has since been implemented.

### 3.8 TestNG

**Decision:** Use TestNG for test execution and assertions.

**Why:** - It provides annotations such as `@Test`, `@BeforeMethod`, and
`@AfterMethod`. - It supports assertions, listeners, groups, data
providers, and parallel execution. - It can continue to be used
alongside Cucumber through the Cucumber-TestNG integration.

### 3.9 BaseTest lifecycle

The current `BaseTest` is responsible for common browser setup and
teardown.

The setup process: 1. Prints a setup message. 2. Loads configuration
properties. 3. Reads browser, base URL, headless, and maximize values.
4. Creates the WebDriver through `DriverFactory`. 5. Maximizes the
browser when configured and not headless.

The teardown process: 1. Prints a teardown message. 2. Checks whether
the driver is non-null. 3. Calls `driver.quit()`.

**Why:** Test classes inherit common browser lifecycle logic instead of
duplicating it.

## 4. Current project structure

The following is the logical structure established during the work. Some
exact filenames or additional classes may exist in the local repository;
compare with the IDE before restructuring anything.

``` text
AutomationSelenium/
├── pom.xml
├── mvnw
├── mvnw.cmd
├── .mvn/
├── .gitignore
├── screenshots/
└── src/
    └── test/
        ├── java/
        │   └── com/
        │       └── vinay/
        │           └── automation/
        │               ├── base/
        │               │   └── BaseTest.java
        │               ├── driver/
        │               │   └── DriverFactory.java
        │               ├── listeners/
        │               │   └── TestListener.java
        │               ├── pages/
        │               │   ├── LoginPage.java
        │               │   ├── ProductsPage.java
        │               │   ├── CartPage.java
        │               │   ├── CheckoutPage.java
        │               │   ├── CheckoutOverviewPage.java
        │               │   └── CheckoutCompletePage.java
        │               ├── tests/
        │               │   ├── FirstTest.java
        │               │   ├── BrowserLaunchTest.java
        │               │   ├── GoogleSearchTest.java
        │               │   ├── SauceDemoCartTest.java
        │               │   ├── SauceDemoCartValidationTest.java
        │               │   └── SauceDemoCheckoutTest.java
        │               └── utils/
        │                   ├── ConfigReader.java
        │                   ├── LocatorReader.java
        │                   └── ScreenshotUtils.java
        └── resources/
            ├── config.properties
            └── locators.properties
```

The temporary `ScreenshotFailureTest.java` was created only to verify
screenshot capture and was intended to be deleted after verification.

## 5. Test workflow implemented

### 5.1 Login

`LoginPage` encapsulates the username, password, and login-button
interactions. The test uses the SauceDemo demo credentials:

-   Username: `standard_user`
-   Password: `secret_sauce`

The successful login is followed by a wait for the products page.

### 5.2 Products page

`ProductsPage` provides actions to add the Sauce Labs Backpack to the
cart and open the cart.

The product interaction was kept in a reusable page method rather than
embedding low-level selectors directly in the test.

A future design requirement is to support product selection dynamically
using a product key/name or selector input, rather than creating a
separate method for every product.

### 5.3 Cart validation

`CartPage` encapsulates cart-page checks and checkout navigation.

The test verifies: - Cart page is displayed. - Product name is
`Sauce Labs Backpack`. - Product quantity is `1`.

### 5.4 Checkout information

`CheckoutPage` accepts customer details through methods such as:

-   `enterFirstName(String)`
-   `enterLastName(String)`
-   `enterPostalCode(String)`
-   `clickContinue()`
-   `enterCustomerInformation(String, String, String)`

The checkout test supplies sample data:

-   First name: `Vinay`
-   Last name: `Kumar`
-   Postal code: `500001`

The values are test data for the demo application, not production
customer data.

### 5.5 Checkout overview and price validation

`CheckoutOverviewPage` reads: - Page title - Product name - Product
price - Subtotal - Tax - Total

The test verifies the product and price, parses currency text into
numeric amounts, and checks:

``` text
subtotal = product price
total = subtotal + tax
```

A small floating-point tolerance is used in the numeric assertions.

The observed successful run reported:

  Field                  Observed value
  --------------- ---------------------
  Product           Sauce Labs Backpack
  Product price                `$29.99`
  Subtotal                     `$29.99`
  Tax                           `$2.40`
  Total                        `$32.39`

The test checks the displayed values and arithmetic. The tax amount is
an observed application value, not a general tax rule.

### 5.6 Order completion

After validating the overview, the test clicks Finish and uses
`CheckoutCompletePage` to read:

-   Confirmation title: `Thank you for your order!`
-   Confirmation message:
    `Your order has been dispatched, and will arrive just as fast as the pony can get there!`

The title and message use different locator keys: -
`complete.page.title` - `complete.page.message`

A previous failure was caused by the title method reading the message
locator. The mapping was corrected so each method reads its
corresponding key.

## 6. Automatic screenshots on test failure

### 6.1 Why this feature was added

When a UI test fails, the browser state at the point of failure is often
valuable evidence. A screenshot helps identify: - Unexpected page
navigation. - Validation messages. - Missing or obscured elements. -
Unexpected overlays. - Incorrect application state.

The goal was to avoid writing screenshot code inside every test method.

### 6.2 Screenshot utility

`ScreenshotUtils.java` was created in:

``` text
src/test/java/com/vinay/automation/utils/ScreenshotUtils.java
```

It: 1. Creates a `screenshots` directory if it does not exist. 2. Builds
a filename from the test method name and timestamp. 3. Uses Selenium's
`TakesScreenshot` interface. 4. Copies the generated PNG to the
screenshots directory. 5. Prints the absolute saved path. 6. Handles
screenshot-related I/O and WebDriver exceptions.

Example filename:

``` text
verifyScreenshotOnFailure_20261212_175030.png
```

### 6.3 TestNG listener

`TestListener.java` was created in:

``` text
src/test/java/com/vinay/automation/listeners/TestListener.java
```

It implements `ITestListener` and handles
`onTestFailure(ITestResult result)`.

The listener: 1. Gets the test instance from the TestNG result. 2.
Checks that the instance extends `BaseTest`. 3. Gets the WebDriver
through a public `getDriver()` method. 4. Calls
`ScreenshotUtils.captureScreenshot(...)` when a driver is available.

`BaseTest` was annotated with:

``` java
@Listeners(TestListener.class)
```

A public getter was added:

``` java
public WebDriver getDriver() {
    return driver;
}
```

**Lifecycle detail:** The listener's failure callback is invoked for a
failed test method before the `@AfterMethod` teardown completes in the
normal TestNG lifecycle, allowing the screenshot to be taken before
`driver.quit()`.

### 6.4 Verification

A temporary `ScreenshotFailureTest` was created with an intentional
assertion failure:

``` java
Assert.fail("Intentional failure to verify screenshot capture");
```

Maven correctly reported one failed test. That `BUILD FAILURE` was
expected because the failure was deliberate. The screenshot file was
confirmed to exist, so automatic screenshot capture was verified.

The temporary test should be removed after verification. Keep
`ScreenshotUtils`, `TestListener`, the listener registration, and the
screenshots folder. Keep generated screenshots out of source control
unless there is a specific reason to commit test evidence.

Add or retain this `.gitignore` entry:

``` gitignore
screenshots/
```

> **Parallel-execution note:** The current listener retrieves the driver
> from the test instance. If parallel execution is introduced, ensure
> the driver lifecycle is thread-safe (for example, with a correctly
> implemented `ThreadLocal<WebDriver>` strategy) and verify that each
> test captures its own browser session. Do not assume parallel safety
> merely because a listener is present.

## 7. Troubleshooting lessons learned

### 7.1 Maven says no goals have been specified

Incorrect:

``` bash
./mvnw -DskipTests=test
```

Correct:

``` bash
./mvnw -DskipTests test
```

`-DskipTests` is a property; `test` is the lifecycle goal.

### 7.2 Locator key not found

Example:

``` text
Locator not found for key: complete.page.messsage
```

The Java key and properties key did not match. Search the workspace for
the misspelled key, correct every occurrence, and rerun the test.

### 7.3 Wrong checkout confirmation text

The test expected `Thank you for your order!` but received the longer
dispatch message. The title and message locators had been mixed up. The
correct mapping is:

``` properties
complete.page.title=className:complete-header
complete.page.message=className:complete-text
```

### 7.4 Checkout did not navigate to step two

The test waited for `checkout-step-two.html` but remained on
`checkout-step-one.html`. We temporarily removed the navigation wait so
diagnostic output could run, then printed: - Current URL. - Checkout
validation error.

A later successful run showed:

``` text
Current URL after Continue: https://www.saucedemo.com/checkout-step-two.html
Checkout error: No checkout validation error displayed
```

This confirmed that the checkout navigation was working in that run.

### 7.5 Eclipse import errors that disappear after re-adding imports

Maven builds succeeded while Eclipse temporarily showed unresolved
imports. This pointed to IDE project/build-path synchronization rather
than necessarily a Java source problem.

Useful Eclipse actions: - Maven → Update Project. - Project → Clean. -
Verify installed JDK and project JRE. - Verify compiler compliance is
supported by the Eclipse release.

Do not repeatedly delete and re-add imports as the normal fix.

### 7.6 Google Password Manager warning in Chrome

A Chrome Password Manager compromised-password warning appeared during
browser automation. It was a browser-level security warning, not a
SauceDemo validation message and not a JavaScript alert.

The `driver.switchTo().alert()` API is for JavaScript alerts,
confirmations, and prompts; it does not control Chrome's
native/browser-level Password Manager interface.

Preferences were added to ChromeOptions to disable ordinary
password-manager prompts:

``` java
Map<String, Object> prefs = new HashMap<>();
prefs.put("credentials_enable_service", false);
prefs.put("profile.password_manager_enabled", false);
options.setExperimentalOption("prefs", prefs);
```

These preferences are not a guarantee that every separate
compromised-password warning will disappear. Keep personal Google
accounts and personal passwords out of automation profiles. Do not
weaken account security or automate dismissal of genuine security
warnings as a substitute for addressing them.

### 7.7 Selenium CDP warning

A successful test logged:

``` text
Unable to find an exact match for CDP version 158,
returning the closest version; found: 156
```

This was a compatibility warning, not a test failure. The observed
Selenium version was `4.52.0`, and Chrome was `158.0.8127.109`. Revisit
Selenium/browser compatibility when selecting future dependency
versions.

### 7.8 SLF4J warning

The successful run also logged:

``` text
No SLF4J providers were found.
Defaulting to no-operation (NOP) logger implementation
```

This indicates that no SLF4J logging provider was configured. It did not
prevent the test from running. A proper logging implementation can be
selected as a later framework improvement.

## 8. Current verified status

The most recent reported execution was:

``` bash
./mvnw -Dtest=SauceDemoCheckoutTest test
```

The output confirmed:

``` text
Tests run: 1, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

The output also confirmed: - The checkout step-two URL was reached. - No
checkout validation error was displayed. - Product and price values were
read. - The order confirmation message was displayed. - Browser teardown
ran.

Automatic screenshot capture on TestNG failure was separately verified
using the temporary intentional-failure test. The user confirmed that
the screenshot file was generated.

### Current milestone summary

  -----------------------------------------------------------------------
  Capability                          Status
  ----------------------------------- -----------------------------------
  Maven build and wrapper             Implemented

  Java 21 configuration               Configured; Eclipse compatibility
                                      needs a suitable IDE release

  Selenium WebDriver                  Implemented

  DriverFactory                       Implemented

  ConfigReader                        Implemented

  LocatorReader and properties-based  Implemented
  locators

  Page Object Model                   Implemented for current flow

  Login and cart tests                Implemented

  Checkout end-to-end test            Passed

  Price arithmetic assertions         Passed

  Order confirmation validation       Passed

  Screenshot utility                  Implemented

  TestNG failure listener             Implemented and verified

  Shared wait utility                 Planned refactoring; verify before
                                      marking complete

  Dynamic product selection           Desired enhancement; verify
                                      implementation status

  Cucumber BDD + TestNG               Not started
  -----------------------------------------------------------------------

## 9. Next milestone: Cucumber BDD + TestNG

The agreed next objective is to add Cucumber BDD without replacing the
existing Selenium framework.

The intended architecture is:

``` text
Feature files (Gherkin)
        |
        v
Step Definitions (Java)
        |
        v
Existing Page Objects
        |
        v
Existing Selenium utilities and DriverFactory
        |
        v
Browser
```

TestNG will remain available for conventional Java tests, while Cucumber
scenarios will be executed through the Cucumber-TestNG integration.

Planned implementation sequence:

1.  Review the current complete `pom.xml`.
2.  Select mutually compatible Cucumber, Cucumber-TestNG, TestNG,
    Selenium, and Java versions.
3.  Add dependencies and plugins carefully.
4.  Create the feature-file directory and first checkout feature.
5.  Create step definitions that call the existing page objects.
6.  Add a Cucumber TestNG runner.
7.  Add Cucumber hooks for scenario-level browser setup and teardown.
8.  Integrate screenshot capture for failed Cucumber scenarios.
9.  Add tags, scenario outlines, data tables, and reports.
10. Configure execution of the TestNG tests and Cucumber suite through
    Maven.

**Important:** The Cucumber dependencies have not yet been added. The
next step is to inspect the current `pom.xml` before making dependency
changes. The existing checkout test should remain runnable while
Cucumber is introduced.

## 10. Working approach for future development

Continue using small, verifiable steps:

1.  Make one focused change.
2.  Save the affected files.
3.  Run a targeted Maven command.
4.  Read the first meaningful error rather than changing several things
    at once.
5.  Confirm the build or test result.
6.  Proceed to the next step.

Prefer targeted commands while developing:

``` bash
./mvnw -Dtest=SauceDemoCheckoutTest test
```

Use a clean build when stale generated output or a full clean
verification is relevant:

``` bash
./mvnw clean test
```

Do not run `clean` automatically for every test execution; it is not
required for normal targeted runs.

------------------------------------------------------------------------

## Final takeaway

The project has progressed from a basic Selenium/TestNG setup to a
working, maintainable UI automation foundation. The key learning is not
just how to write Selenium commands, but how to separate
responsibilities:

-   Maven manages the build.
-   DriverFactory manages browser creation.
-   ConfigReader manages runtime configuration.
-   LocatorReader manages selector lookup.
-   Page Objects manage page interactions.
-   TestNG manages test execution and assertions.
-   TestListener and ScreenshotUtils capture failure evidence.

The next stage is to add a business-readable BDD layer with Cucumber
while preserving and reusing these components.
