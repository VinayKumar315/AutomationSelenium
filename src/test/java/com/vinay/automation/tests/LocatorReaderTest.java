package com.vinay.automation.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.vinay.automation.utils.LocatorReader;

public class LocatorReaderTest
{

    @Test
    public void verifyLocatorReading()
    {
        By usernameLocator = LocatorReader.getLocator("login.username");

        By passwordLocator = LocatorReader.getLocator("login.password");

        By loginButtonLocator = LocatorReader.getLocator("login.button");


        System.out.println("Username Locator: "+usernameLocator);
        System.out.println("Password Locator: "+passwordLocator);
        System.out.println("Login Button Locator: "+loginButtonLocator);

        Assert.assertNotNull(usernameLocator);
        Assert.assertNotNull(passwordLocator);
        Assert.assertNotNull(loginButtonLocator);
    }
}
