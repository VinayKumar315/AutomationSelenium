
package com.vinay.automation.context;

import org.openqa.selenium.WebDriver;

public class TestContext {

    private WebDriver driver;
    private String baseUrl;

    public WebDriver getDriver() {
        return driver;
    }

    public void setDriver(WebDriver driver) {
        this.driver = driver;
    }

    public String getBaseUrl() {
        return baseUrl;
    }

    public void setBaseUrl(String baseUrl) {
        this.baseUrl = baseUrl;
    }
}
