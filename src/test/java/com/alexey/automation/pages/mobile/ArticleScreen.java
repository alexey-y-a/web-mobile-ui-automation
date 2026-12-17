package com.alexey.automation.pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import java.util.Map;
import org.openqa.selenium.By;

public class ArticleScreen extends BaseMobilePage {

    private static final By PAGE_WEB_VIEW = By.id("org.wikipedia:id/page_web_view");
    private static final By LANGUAGE_BUTTON = By.id("org.wikipedia:id/page_language");
    private static final By TOOLBAR_TIP = By.xpath("//*[@text='Got it']");

    public ArticleScreen(AndroidDriver driver) {
        super(driver);
    }

    public ArticleScreen waitForLoaded(String title) {
        waitForVisible(PAGE_WEB_VIEW);
        waitForVisible(textLocator(title));
        dismissToolbarTipIfPresent();
        return this;
    }

    public boolean isTitleDisplayed(String title) {
        return waitForVisible(textLocator(title)).isDisplayed();
    }

    public boolean isTextDisplayed(String text) {
        return waitForVisible(textLocator(text)).isDisplayed();
    }

    public ArticleScreen waitForText(String text) {
        waitForVisible(textLocator(text));
        return this;
    }

    public LanguagesScreen openLanguages() {
        click(LANGUAGE_BUTTON);
        return new LanguagesScreen(driver).waitForLoaded();
    }

    public ArticleScreen scrollToText(String text) {
        By locator = textLocator(text);
        for (int attempt = 0; attempt < 12; attempt++) {
            if (isDisplayedNow(locator)) {
                return this;
            }
            scrollDown();
        }

        waitForVisible(locator);
        return this;
    }

    private void dismissToolbarTipIfPresent() {
        if (isDisplayedNow(TOOLBAR_TIP)) {
            click(TOOLBAR_TIP);
        }
    }

    private void scrollDown() {
        driver.executeScript("mobile: scrollGesture", Map.<String, Object>of(
                "left", 100,
                "top", 500,
                "width", 880,
                "height", 1500,
                "direction", "down",
                "percent", 0.75
        ));
    }

    private By textLocator(String text) {
        return By.xpath("//android.widget.TextView[@text='" + text + "']");
    }
}
