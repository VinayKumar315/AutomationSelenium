package com.vinay.automation.utils;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtils
{
    public WebDriverWait wait;

    //construtor
    public WaitUtils(WebDriver driver)
    {
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }


    //wait until element is visible
    public WebElement waitForVisibility(By locator)
    {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }


    //wait until element is clickable
    public WebElement waitForClickable(By locator)
    {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    //wait until element contains expected text
    public void waitForUrlContains(String expectedUrl)
    {
        wait.until(ExpectedConditions.urlContains(expectedUrl));
    }
}
