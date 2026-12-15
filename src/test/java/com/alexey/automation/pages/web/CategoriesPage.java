package com.alexey.automation.pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CategoriesPage extends BasePage {

    private static final By HEADING = By.id("main-categories");

    public CategoriesPage(WebDriver driver) {
        super(driver);
    }

    public CategoriesPage waitForLoaded() {
        waitForUrlContains("/ebooks/categories");
        waitForVisible(HEADING);
        return this;
    }

    public String getHeading() {
        return waitForVisible(HEADING).getText().trim();
    }

    public BookshelfPage openCategory(String categoryName) {
        click(By.linkText(categoryName));
        return new BookshelfPage(driver).waitForLoaded();
    }
}
