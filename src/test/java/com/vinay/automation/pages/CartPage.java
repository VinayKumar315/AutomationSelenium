package com.vinay.automation.pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.vinay.automation.utils.LocatorReader;

public class CartPage
{
    private WebDriver driver;
    private WebDriverWait wait;


    //constructor
    public CartPage(WebDriver driver)
    {
        this.driver =driver;

        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    }

    // Verify cart page is displayed
    public boolean isCartPageDisplayed()
    {
        return wait.until(ExpectedConditions.textToBePresentInElementLocated(LocatorReader.getLocator("cart.page.title"),
                "Your Cart"
            )
        );
    }


    //Get product name from cart
    public String getProductName()
    {
        WebElement productName = wait.until(ExpectedConditions.visibilityOfElementLocated(LocatorReader.getLocator("cart.item.name")));

        return productName.getText();
    }


    //get product quantity from cart
    public String getProductQuantity()
    {
        WebElement quantity = wait.until(ExpectedConditions.visibilityOfElementLocated(LocatorReader.getLocator("cart.item.quantity")));
         return quantity.getText();
    }


    //click  checkout buton
    public void clickCheckout()
    {
        WebElement checkoutButton = wait.until(ExpectedConditions.elementToBeClickable(LocatorReader.getLocator("cart.checkout.button")));

        checkoutButton.click();
    }


}
