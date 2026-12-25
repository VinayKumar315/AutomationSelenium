package com.vinay.automation.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.vinay.automation.base.BaseTest;
import com.vinay.automation.pages.LoginPage;

public class SauceDemoLoginTest extends BaseTest
{
    @Test
    public void verifySuccessfulLogin()
    {
        //open saucedemo
        driver.get(baseUrl);

        //Create Login page object
        LoginPage loginPage = new LoginPage(driver);

        //login with valid credentials
        loginPage.login("standard_user", "secret_sauce");

        //wait for successful navigation
        loginPage.waitForSuccessfulLogin();

        //verify inventory page url
        String actualUrl = driver.getCurrentUrl();

        System.out.println("Current URL: "+actualUrl);

        Assert.assertTrue(actualUrl.contains("inventory.html"), "login failed: Inventory page was not displayed!");

    }


    @Test
    public void verifyInvalidLogin()
    {
        //open Sauce Demo
        driver.get(baseUrl);


        //Create login page object
        LoginPage loginPage = new LoginPage(driver);

        //login with invalid credentials
        loginPage.login("invalid_user", "wrong_password");


        //capture error message
        String actualError = loginPage.getLoginErrorMessage();

        System.out.println("Login Error"+actualError);


        //verify error message
        Assert.assertTrue(actualError.contains("Username and password do not match"), "Expected login error message was not displayed!");



    }
}
