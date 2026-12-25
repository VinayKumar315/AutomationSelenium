package com.vinay.automation.base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;

import com.vinay.automation.driver.DriverFactory;
import com.vinay.automation.listeners.TestListener;
import com.vinay.automation.utils.ConfigReader;

@Listeners(TestListener.class)
public class BaseTest
{
    protected WebDriver driver;
    protected String baseUrl;

    @BeforeMethod
    public void setup()
    {
        System.out.println("Driver setup!");


        //load configurations
        ConfigReader.loadProperties();

        //Read configuration values
        String browser = ConfigReader.getProperty("browser");
        baseUrl = ConfigReader.getProperty("baseUrl");

        boolean headless = Boolean.parseBoolean( ConfigReader.getProperty("headless"));

        boolean maximize = Boolean.parseBoolean( ConfigReader.getProperty("maximize"));


        //  create browser through DriverFactory
        driver = DriverFactory.createDriver(browser, headless);



        //Window configuration
        if(maximize && !headless)
            driver.manage().window().maximize();


        System.out.println("Browser: "+browser);
        System.out.println("Base URL: "+baseUrl);
        System.out.println("Headless: "+headless);
        System.out.println("Maximize: "+maximize);

    }

    public WebDriver getDriver() {
        return driver;
    }

    @AfterMethod(alwaysRun =true)
    public void teardown()
    {
        /*try {
            //Thread.sleep(20000);
        } catch (InterruptedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();

        }; */
        System.out.println("Browser Teardown!");
        if(driver!=null)
            driver.quit();
    }

}
