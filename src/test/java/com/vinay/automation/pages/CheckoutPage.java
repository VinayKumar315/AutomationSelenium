package com.vinay.automation.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.vinay.automation.utils.LocatorReader;

public class CheckoutPage
{

    private WebDriver driver;
    private WebDriverWait wait;

    //constructor
    public CheckoutPage(WebDriver driver)
    {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    }

    //Enter first name
    public void enterFirstName(String firstName)
    {
        WebElement firstNameField = wait.until(ExpectedConditions.visibilityOfElementLocated(LocatorReader.getLocator("checkout.firstName")));
        firstNameField.sendKeys(firstName);
    }

    //Enter last name
    public void enterLastName(String lastName)
    {
        WebElement lastNameField = wait.until(ExpectedConditions.visibilityOfElementLocated(LocatorReader.getLocator("checkout.lastName")));
        lastNameField.sendKeys(lastName);
    }


    //Enter postal code
    public void enterPostalCode(String postalCode)
    {
        WebElement postalCodeField = wait.until(ExpectedConditions.visibilityOfElementLocated(LocatorReader.getLocator("checkout.postalCode")));
        postalCodeField.sendKeys(postalCode);
    }



    //Click continue
    public void clickContinue()
    {
        WebElement continueButton = wait.until(ExpectedConditions.elementToBeClickable(LocatorReader.getLocator("checkout.continueButton")));
        continueButton.click();

        // Wait until the checkout overview page loads
        wait.until(ExpectedConditions.urlContains("checkout-step-two.html"));

    }

    //complete customer information
    public void enterCustomerInformation( String firstName, String lastName, String postalCode)
    {
        enterFirstName(firstName);
        enterLastName(lastName);
        enterPostalCode(postalCode);
        clickContinue();

    }



    // Check whether checkout validation error message is displayed
    public String getErrorMessage()
    {
        try
        {
            WebElement error = wait.until(ExpectedConditions.visibilityOfElementLocated(LocatorReader.getLocator("checkout.error")));

            return error.getText();
        }
        catch(Exception e)
        {
            return "No checkout validation error displayed";
        }

    }

}
