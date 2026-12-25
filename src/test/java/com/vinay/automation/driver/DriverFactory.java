package com.vinay.automation.driver;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.safari.SafariDriver;

public class DriverFactory {

    public static WebDriver createDriver( String browser, boolean headless)
    {
        if(browser==null || browser.isBlank())
        {
            throw new IllegalArgumentException(" Browser name cannot be empty");
        }



        switch (browser.trim().toLowerCase())
        {
        case "chrome":{
            ChromeOptions options = new ChromeOptions();

            Map<String, Object> prefs = new HashMap<>();

            prefs.put("credentials_enable_service", false);
            prefs.put("profile.password_manager_enabled", false);

            options.setExperimentalOption("prefs", prefs);

            if(headless)
            {
                options.addArguments("--headless=new");
                options.addArguments("--window-size=1920,1080");
            }

            return new ChromeDriver(options);
        }

        case "brave":
        {
            ChromeOptions options = new ChromeOptions();

            Map<String, Object> prefs = new HashMap<>();

            prefs.put("credentials_enable_service", false);
            prefs.put("profile.password_manager_enabled", false);

            options.setExperimentalOption("prefs", prefs);
            options.setBinary("/Applications/Brave Browser.app/Contents/MacOS/Brave Browser");

            if(headless) {

                options.addArguments("--headless=new");
                options.addArguments("--window-size=1920,1080");
            }

            return new ChromeDriver();

        }


        case "safari":
        {
            if(headless)
            {
                throw new IllegalArgumentException("Safari doesn't support headless execution");
            }

            return new SafariDriver();
        }

        case "firefox":
        {
            FirefoxOptions options = new FirefoxOptions();

            if(headless)
            {
                options.addArguments("-headless");
            }

            return new FirefoxDriver(options);
        }

        case "edge":
        {
            EdgeOptions options = new  EdgeOptions();

            if(headless)
            {
                options.addArguments("--headless=new");
                options.addArguments("--window-size=1920,1080");
            }

            return new EdgeDriver(options);

        }


        default:
            {

                throw new IllegalArgumentException("Unsupported browser: "+ browser);
            }
        }


    }

}
