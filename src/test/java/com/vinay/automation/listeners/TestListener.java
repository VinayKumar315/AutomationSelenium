package com.vinay.automation.listeners;

import org.testng.ITestListener;
import org.testng.ITestResult;

import com.vinay.automation.base.BaseTest;
import com.vinay.automation.utils.ScreenshotUtils;

public class TestListener implements ITestListener
{
    @Override
    public void onTestFailure(ITestResult result)
    {
        Object testInstance = result.getInstance();

        if(testInstance instanceof BaseTest)
        {
            BaseTest baseTest = (BaseTest)testInstance;

            if(baseTest.getDriver() != null)
            {
                String testName = result.getMethod().getMethodName();
                ScreenshotUtils.captureScreenshot(baseTest.getDriver(), testName);
            }
        }
    }
}
