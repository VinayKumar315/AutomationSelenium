package com.vinay.automation.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.vinay.automation.base.BaseTest;
import com.vinay.automation.pages.GoogleHomePage;

public class GoogleSearchTest extends BaseTest
{
    @Test
    public void verifyGoogleSearch()
    {
        driver.get(baseUrl);

        GoogleHomePage googlePage  = new GoogleHomePage(driver);

        String searchText = "Selenium WebDriver";

        googlePage.enterSearchText(searchText);

        googlePage.submitSearch();

        //wait until the google displays the search results title
        googlePage.waitForSearchResults(searchText);


        String actualTitle = googlePage.getPageTitle();


        System.out.println("Search Page Title: "+actualTitle);

        Assert.assertTrue(actualTitle.contains("Selenium WebDriver"), "Google search verification failed!");


    }



}
