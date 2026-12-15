package com.alexey.automation.pages.web;

import com.alexey.automation.config.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

    private static final By LOGO = By.id("main_logo");
    private static final By SEARCH_INPUT = By.cssSelector("input.search-input");
    private static final By SEARCH_BUTTON = By.cssSelector("button.search-button");
    private static final By SLOGAN = By.id("slogan");
    private static final By MAIN_CATEGORIES_LINK = By.cssSelector(".main-links a.link-main-categories");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public HomePage open() {
        driver.get(ConfigReader.get("web.base.url"));
        waitForUrlContains("gutenberg.org");
        waitForVisible(LOGO);
        return this;
    }

    public boolean isLogoDisplayed() {
        return waitForVisible(LOGO).isDisplayed();
    }

    public boolean isSearchFormDisplayed() {
        return waitForVisible(SEARCH_INPUT).isDisplayed()
                && waitForVisible(SEARCH_BUTTON).isDisplayed();
    }

    public String getSlogan() {
        return waitForVisible(SLOGAN).getText();
    }

    public boolean isMainCategoriesLinkDisplayed() {
        return waitForVisible(MAIN_CATEGORIES_LINK).isDisplayed();
    }

    public SearchResultsPage search(String query) {
        type(SEARCH_INPUT, query);
        click(SEARCH_BUTTON);
        return new SearchResultsPage(driver).waitForLoaded();
    }

    public CategoriesPage openCategories() {
        click(MAIN_CATEGORIES_LINK);
        return new CategoriesPage(driver).waitForLoaded();
    }
}
