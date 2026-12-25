package com.vinay.automation.pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.vinay.automation.utils.LocatorReader;
import com.vinay.automation.utils.WaitUtils;


public class ProductsPage
{
    private WebDriver driver;
    private WebDriverWait wait;


    //Constructor
    public ProductsPage(WebDriver driver)
    {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    }


    //verify products page is displayed
    public boolean isProductsPageDisplayed()
    {
        WebElement title = wait.until(ExpectedConditions.visibilityOfElementLocated(LocatorReader.getLocator("products.page.title")));

        return title.getText().equals("Products");

    }


      // Add Sauce Labs Backpack to cart
    public void addBackpackToCart() {

        WebElement addButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        LocatorReader.getLocator("products.backpack.addButton")
                )
        );

        addButton.click();
    }

    //Add any product using a selenium locator
    public void addProductToCart(String locatorStrategy, String locatorValue)
    {
        WaitUtils waitUtils = new WaitUtils(driver);

        WebElement addButton = waitUtils.waitForClickable(LocatorReader.getLocator(locatorStrategy));

        addButton.click();
    }

    //Get cart badge count
    public String getCartBadgeCount()
    {
        WebElement badge  =wait.until(ExpectedConditions.visibilityOfElementLocated(LocatorReader.getLocator("products.cart.badge")));

        return badge.getText();
    }


    //open shopping cart
    public void openCart()
    {
        WebElement cartIcon = wait.until(ExpectedConditions.elementToBeClickable(LocatorReader.getLocator("products.cart.icon")));

        cartIcon.click();
    }






}
