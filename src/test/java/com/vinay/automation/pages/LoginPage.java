package com.vinay.automation.pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.vinay.automation.utils.LocatorReader;

public class LoginPage
{
    private WebDriver driver;

    // Constructor
    public LoginPage(WebDriver driver)
    {
        this.driver = driver;
    }

    //Enter username
    public void enterUsername(String username)
    {
        driver.findElement(LocatorReader.getLocator("login.username")).sendKeys(username);;
    }

    //Enter password
    public void enterPassword(String password)
    {
        driver.findElement(LocatorReader.getLocator("login.password")).sendKeys(password);
    }

    //click login button
    public void clickLoginButton()
    {
        driver.findElement(LocatorReader.getLocator("login.button")).click();
    }


    // Complete login operation
    public void login(String username, String password)
    {
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();

    }

    //get Login error message
    public String getLoginErrorMessage()
    {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        return wait.until(ExpectedConditions.visibilityOfElementLocated(LocatorReader.getLocator("login.error"))).getText();
    }


    public void waitForSuccessfulLogin()
    {
        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));

        wait.until(ExpectedConditions.urlContains("inventory.html"));
    }

}
