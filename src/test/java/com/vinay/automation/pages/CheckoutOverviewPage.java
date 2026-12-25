package com.vinay.automation.pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.vinay.automation.utils.LocatorReader;

public class CheckoutOverviewPage
{
    private WebDriver driver;
    private WebDriverWait wait;


    //constructor
    public CheckoutOverviewPage(WebDriver driver)
    {
        this.driver = driver;
        wait = new WebDriverWait(driver,Duration.ofSeconds(10));
    }


    public String getOverviewPageTitle()
    {
        WebElement title = wait.until(ExpectedConditions.visibilityOfElementLocated(LocatorReader.getLocator("overview.page.title")));
        return title.getText();

    }

    // Get product name
    public String getProductName()
    {
        WebElement productName  = wait.until(ExpectedConditions.visibilityOfElementLocated(LocatorReader.getLocator("overview.product.name")));
        return productName.getText();
    }

    //Get product price
    public String getProductPrice()
    {
        WebElement productPrice = wait.until(ExpectedConditions.visibilityOfElementLocated(LocatorReader.getLocator("overview.product.price")));
        return productPrice.getText();

    }


    // get subtotal
    public String getSubtotal()
    {
        WebElement subtotal = wait.until(ExpectedConditions.visibilityOfElementLocated(LocatorReader.getLocator("overview.subtotal")));
        return subtotal.getText();
    }

    //get tax
    public String getTax()
    {
        WebElement tax = wait.until(ExpectedConditions.visibilityOfElementLocated(LocatorReader.getLocator("overview.tax")));
        return tax.getText();
    }

    //get total
    public String getTotal()
    {
        WebElement total = wait.until(ExpectedConditions.visibilityOfElementLocated(LocatorReader.getLocator("overview.total")));
        return total.getText();
    }


    //finish order
    public void clickFinish()
    {
        WebElement finishButton = wait.until(ExpectedConditions.elementToBeClickable(LocatorReader.getLocator("overview.finishButton")));
        finishButton.click();
    }


}
