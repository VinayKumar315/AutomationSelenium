package com.vinay.automation.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

import org.openqa.selenium.By;

public class LocatorReader
{
    private static Properties locators;


    //load locator properties
    public static void loadLocators()
    {
        locators = new Properties();

        try(InputStream input = LocatorReader.class.getClassLoader().getResourceAsStream("locators.properties"))
        {
            if(input == null)
            {
                throw new RuntimeException("locators.properties file not found");
            }

            locators.load(input);
        }
        catch(IOException e)
        {
            throw new RuntimeException("Failed to load locators.properties",e);
        }

    }


    //Read locator and convert it into Selenium By
    public static By getLocator(String key)
    {
        if( locators == null)
        {
            loadLocators();
        }

        String locatorValue = locators.getProperty(key);

        System.out.println("the value of "+key+" is: "+locatorValue);

        if(locatorValue == null || locatorValue.isBlank())
        {
            throw new RuntimeException("Locator not found for key: "+key);
        }

        String[] parts = locatorValue.split(":",2);



        if(parts.length != 2 || parts[0].isBlank() || parts[1].isBlank())
        {
            throw new RuntimeException("invalid locator format for key: "+key);
        }

        String strategy = parts[0].trim();
        String value = parts[1].trim();

        switch(strategy.toLowerCase())
        {
            case "id":
                return By.id(value);

            case "name":
                return By.name(value);

            case "xpath":
                return By.xpath(value);

            case "css":
                return By.cssSelector(value);

            case "classname":
                return  By.className(value);

            case "tagname":
                return By.tagName(value);

            case "linktext":
                return By.linkText(value);

            case "partiallinktex":
                return By.partialLinkText(value);

            default:
                throw new IllegalArgumentException("Unsupported locator strategy: "+strategy);
        }
    }


    public static By getLocator(String strategy, String value)
    {
        if(strategy == null || strategy.isBlank())
        {
            throw new IllegalArgumentException("Locator strategy cannot be empty!");
        }


        if(value == null || value.isBlank())
        {
            throw new IllegalArgumentException("Locator value cannot be empty!");
        }


        switch(strategy.trim().toLowerCase())
        {
            case "id":
                return By.id(value);

            case "name":
                return By.name(value);

            case "xpath":
                return By.xpath(value);

            case "css":
                return By.cssSelector(value);

            case "classname":
                return By.className(value);

            case "tagname":
                return By.tagName(value);

            case "linktext":
                return By.linkText(value);

            case "partialLinkText":
                return By.partialLinkText(value);

            default:
                throw new IllegalArgumentException("Unsupported locator strategy: "+strategy);
        }


    }





}
