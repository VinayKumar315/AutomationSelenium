package com.vinay.automation.utils;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;

public class ScreenshotUtils
{
    public static String captureScreenshot(WebDriver driver, String testName)
    {
        try
        {
            //Create screenshots folder if it doesn't exist
            Path screenshotFolder = Paths.get("screenshot");
            Files.createDirectories(screenshotFolder);

            //Generate a unique timestamp
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));

            //create screenshot file name
            String fileName  = testName.replaceAll("[^a-zA-Z0-9-_]","_") + "_" + timestamp + ".png";

            Path destination = screenshotFolder.resolve(fileName);


            //Capture and save screenshot
            File source  =((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);

            Files.copy(source.toPath(), destination, StandardCopyOption.REPLACE_EXISTING);

            System.out.println("Screenshot saved: "+ destination.toAbsolutePath());

            return destination.toString();

        }
        catch(IOException|WebDriverException e)
        {
            System.out.println("Screenshot capture failed" + e.getMessage());
            return null;
        }
    }

}
