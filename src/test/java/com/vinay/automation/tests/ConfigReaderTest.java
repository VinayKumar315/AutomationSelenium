
package com.vinay.automation.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.vinay.automation.utils.ConfigReader;


public class ConfigReaderTest {

    @Test
    public void verifyConfigProperties() {

        String browser = ConfigReader.getProperty("browser");
        String baseUrl = ConfigReader.getProperty("baseUrl");
        String executionMode = ConfigReader.getProperty("executionMode");

        System.out.println("Browser: " + browser);
        System.out.println("Base URL: " + baseUrl);
        System.out.println("Execution Mode: " + executionMode);

        Assert.assertEquals(browser, "chrome",
                "Browser configuration mismatch!");

        Assert.assertEquals(baseUrl, "https://www.saucedemo.com/",
                "Base URL configuration mismatch!");

        Assert.assertEquals(executionMode, "local",
                "Execution mode configuration mismatch!");
    }
}
