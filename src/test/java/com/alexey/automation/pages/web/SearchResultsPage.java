package com.alexey.automation.pages.web;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SearchResultsPage extends BasePage {

    private static final By HEADING = By.cssSelector("#content h1");
    private static final By RESULT_TITLES = By.cssSelector("ul.results li.booklink span.title");
    private static final By NO_RESULTS_MESSAGE = By.cssSelector("ul.results li.grayed span.title");

    public SearchResultsPage(WebDriver driver) {
        super(driver);
    }

    public SearchResultsPage waitForLoaded() {
        waitForUrlContains("/ebooks/search/");
        waitForVisible(HEADING);
        return this;
    }

    public String getHeading() {
        return waitForVisible(HEADING).getText();
    }

    public List<String> getResultTitles() {
        return waitForAllVisible(RESULT_TITLES).stream()
                .map(element -> element.getText().trim())
                .toList();
    }

    public String getNoResultsMessage() {
        return waitForVisible(NO_RESULTS_MESSAGE).getText().trim();
    }

    public BookPage openBook(String title) {
        By bookLink = By.xpath("//li[contains(concat(' ', normalize-space(@class), ' '), ' booklink ')]"
                + "//span[@class='title' and normalize-space()='" + title + "']/ancestor::a[1]");
        click(bookLink);
        return new BookPage(driver).waitForLoaded();
    }
}
