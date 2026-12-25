
package com.vinay.automation.hooks;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import org.openqa.selenium.WebDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

import com.vinay.automation.context.TestContext;
import com.vinay.automation.driver.DriverFactory;
import com.vinay.automation.utils.ConfigReader;
import com.vinay.automation.utils.ScreenshotUtils;

public class Hooks {

    private final TestContext context;

    public Hooks(TestContext context) {
        this.context = context;
    }

    @Before
    public void setUp() {

        System.out.println("Cucumber browser setup started!");

        ConfigReader.loadProperties();

        String browser = ConfigReader.getProperty("browser");
        String baseUrl = ConfigReader.getProperty("baseUrl");

        boolean headless = Boolean.parseBoolean(
                ConfigReader.getProperty("headless"));

        boolean maximize = Boolean.parseBoolean(
                ConfigReader.getProperty("maximize"));

        WebDriver driver = DriverFactory.createDriver(browser, headless);

        context.setDriver(driver);
        context.setBaseUrl(baseUrl);

        if (maximize && !headless) {
            driver.manage().window().maximize();
        }

        driver.get(baseUrl);

        System.out.println("Browser: " + browser);
        System.out.println("Base URL: " + baseUrl);
        System.out.println("Cucumber browser setup completed!");
    }

    @After
    public void tearDown(Scenario scenario) {

        System.out.println("Cucumber browser teardown started!");

        WebDriver driver = context.getDriver();

        try {

            if (scenario.isFailed() && driver != null) {

                System.out.println("Scenario failed! Capturing screenshot...");

                String screenshotPath = ScreenshotUtils.captureScreenshot(
                        driver, scenario.getName());

                if (screenshotPath != null) {

                    byte[] screenshot = Files.readAllBytes(
                            Path.of(screenshotPath));

                    scenario.attach(
                            screenshot,
                            "image/png",
                            "Failure screenshot");

                    System.out.println("Screenshot attached to Cucumber report!");
                }
            }

        } catch (IOException e) {

            System.out.println("Unable to attach screenshot: " + e.getMessage());

        } finally {

            if (driver != null) {
                driver.quit();
            }

            System.out.println("Cucumber browser teardown completed!");
        }
    }
}
