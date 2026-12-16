package com.alexey.automation.listeners;

import com.alexey.automation.tests.web.BaseWebTest;
import com.alexey.automation.utils.ScreenshotUtils;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class WebTestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        Object instance = result.getInstance();
        if (instance instanceof BaseWebTest test && test.getDriver() != null) {
            ScreenshotUtils.takeScreenshot(test.getDriver(), result.getName());
        }
    }
}
