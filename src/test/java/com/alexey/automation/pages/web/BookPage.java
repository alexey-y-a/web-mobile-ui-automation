package com.alexey.automation.pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BookPage extends BasePage {

    private static final By BOOK_TITLE = By.id("book_title");
    private static final By DOWNLOAD_HEADING = By.id("download_options_header");

    public BookPage(WebDriver driver) {
        super(driver);
    }

    public BookPage waitForLoaded() {
        waitForUrlContains("/ebooks/");
        waitForVisible(BOOK_TITLE);
        return this;
    }

    public String getBookTitle() {
        return waitForVisible(BOOK_TITLE).getText().trim();
    }

    public String getDownloadHeading() {
        return waitForVisible(DOWNLOAD_HEADING).getText().trim();
    }
}
