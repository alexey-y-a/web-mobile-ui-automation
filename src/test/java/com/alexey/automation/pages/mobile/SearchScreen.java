package com.alexey.automation.pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class SearchScreen extends BaseMobilePage {

    private static final By SEARCH_CARD = By.id("org.wikipedia:id/search_card");
    private static final By SEARCH_INPUT = By.id("org.wikipedia:id/search_src_text");
    private static final By WIDGET_PROMO_CLOSE = By.xpath("//*[@content-desc='Close']");

    public SearchScreen(AndroidDriver driver) {
        super(driver);
    }

    public SearchScreen waitForLoaded() {
        wait.until(ignored -> isDisplayedNow(SEARCH_CARD) || isDisplayedNow(WIDGET_PROMO_CLOSE));
        closeSearchWidgetPromoIfPresent();
        waitForVisible(SEARCH_CARD);
        return this;
    }

    public SearchScreen search(String query) {
        click(SEARCH_CARD);
        waitForVisible(SEARCH_INPUT);
        type(SEARCH_INPUT, query);
        return this;
    }

    public boolean isResultDisplayed(String title) {
        By resultTitle = By.xpath("//android.widget.TextView[@text='" + title + "']");
        return waitForVisible(resultTitle).isDisplayed();
    }

    public ArticleScreen openResult(String title) {
        By resultRow = By.xpath("//android.widget.TextView[@text='" + title + "']/..");
        click(resultRow);
        return new ArticleScreen(driver).waitForLoaded(title);
    }

    private void closeSearchWidgetPromoIfPresent() {
        if (isDisplayedNow(WIDGET_PROMO_CLOSE)) {
            click(WIDGET_PROMO_CLOSE);
        }
    }
}
