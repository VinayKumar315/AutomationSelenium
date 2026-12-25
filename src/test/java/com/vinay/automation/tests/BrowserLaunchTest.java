
package com.vinay.automation.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.vinay.automation.base.BaseTest;

public class BrowserLaunchTest extends BaseTest {

    @Test
    public void verifyApplicationTitle() {

        driver.get(baseUrl);

        String actualTitle = driver.getTitle();

        System.out.println("Actual title: " + actualTitle);

        String expectedTitle = "Swag Labs";

        Assert.assertEquals(
            actualTitle,
            expectedTitle,
            "Application title verification failed!"
        );
    }

    @Test
    public void verifyApplicationUrl() {

        driver.get(baseUrl);

        String actualUrl = driver.getCurrentUrl();

        System.out.println("Actual URL: " + actualUrl);

        Assert.assertTrue(
            actualUrl.contains("saucedemo.com"),
            "Application URL verification failed!"
        );
    }
}
