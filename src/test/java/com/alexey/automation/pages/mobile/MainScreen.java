package com.alexey.automation.pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class MainScreen extends BaseMobilePage {

    private static final By HOME_TAB = By.id("org.wikipedia:id/nav_tab_home");
    private static final By SEARCH_TAB = By.id("org.wikipedia:id/nav_tab_search");
    private static final By ONBOARDING_FORWARD = By.xpath("//*[@content-desc='Forward']");
    private static final By ONBOARDING_SKIP = By.xpath("//*[@text='Skip']");

    public MainScreen(AndroidDriver driver) {
        super(driver);
    }

    public MainScreen waitForLoaded() {
        skipOnboardingIfPresent();
        waitForVisible(SEARCH_TAB);
        return this;
    }

    public boolean isHomeTabDisplayed() {
        return waitForVisible(HOME_TAB).isDisplayed();
    }

    public boolean isSearchTabDisplayed() {
        return waitForVisible(SEARCH_TAB).isDisplayed();
    }

    public SearchScreen openSearch() {
        click(SEARCH_TAB);
        return new SearchScreen(driver).waitForLoaded();
    }

    private void skipOnboardingIfPresent() {
        for (int step = 0; step < 6; step++) {
            if (isDisplayedNow(ONBOARDING_SKIP)) {
                click(ONBOARDING_SKIP);
                return;
            }

            if (!isDisplayedNow(ONBOARDING_FORWARD)) {
                return;
            }

            click(ONBOARDING_FORWARD);
            pause(600);
        }
    }

    private void pause(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Interrupted while skipping onboarding", e);
        }
    }
}
