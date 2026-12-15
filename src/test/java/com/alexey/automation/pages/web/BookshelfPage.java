package com.alexey.automation.pages.web;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BookshelfPage extends BasePage {

    private static final By HEADING = By.cssSelector("#content h1");
    private static final By RESULT_TITLES = By.cssSelector("ul.results li.booklink span.title");

    public BookshelfPage(WebDriver driver) {
        super(driver);
    }

    public BookshelfPage waitForLoaded() {
        waitForUrlContains("/ebooks/bookshelf/");
        waitForVisible(HEADING);
        return this;
    }

    public String getHeading() {
        return waitForVisible(HEADING).getText().trim();
    }

    public List<String> getBookTitles() {
        return waitForAllVisible(RESULT_TITLES).stream()
                .map(element -> element.getText().trim())
                .toList();
    }
}
