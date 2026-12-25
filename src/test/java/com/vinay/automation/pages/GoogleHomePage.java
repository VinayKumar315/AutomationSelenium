package com.vinay.automation.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class GoogleHomePage
{
    private WebDriver driver;


    //Locator
    private By searchBox = By.name("q");


    // constructor
    public GoogleHomePage(WebDriver driver)
    {
        this.driver = driver;
    }

    //Enter Search Text
    public void enterSearchText(String searchText)
    {
        WebElement searchElement = driver.findElement(searchBox);
        searchElement.sendKeys(searchText);
    }


    //submit search
    public void submitSearch()
    {
        driver.findElement(searchBox).sendKeys(Keys.ENTER);
    }

    public void waitForSearchResults(String searchText)
    {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        wait.until(ExpectedConditions.titleContains(searchText));
    }


    //Get Page title
    public String getPageTitle()
    {
        return driver.getTitle();
    }

}
