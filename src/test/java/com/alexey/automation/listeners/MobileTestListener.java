package com.alexey.automation.listeners;

import com.alexey.automation.tests.mobile.BaseMobileTest;
import com.alexey.automation.utils.ScreenshotUtils;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class MobileTestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        Object instance = result.getInstance();
        if (instance instanceof BaseMobileTest test && test.getDriver() != null) {
            ScreenshotUtils.takeScreenshot(test.getDriver(), result.getName());
        }
    }
}
