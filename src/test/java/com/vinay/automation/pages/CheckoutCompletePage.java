package com.vinay.automation.pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.vinay.automation.utils.LocatorReader;

public class CheckoutCompletePage
{
    private WebDriver driver;
    private WebDriverWait wait;


    //constructor
    public CheckoutCompletePage(WebDriver driver)
    {
        this.driver =driver;
        wait = new WebDriverWait(driver,Duration.ofSeconds(10));

    }

    //Get confirmation heading
    public String getConfirmationTitle()
    {
        WebElement title = wait.until(ExpectedConditions.visibilityOfElementLocated(LocatorReader.getLocator("complete.page.title")));
        return title.getText();

    }

    //Get confirmation message
    public String getConfirmationMessage()
    {
        WebElement message = wait.until(ExpectedConditions.visibilityOfElementLocated(LocatorReader.getLocator("complete.page.message")));
        return message.getText();
    }


}
