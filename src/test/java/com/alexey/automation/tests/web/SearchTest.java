package com.alexey.automation.tests.web;

import com.alexey.automation.pages.web.HomePage;
import com.alexey.automation.pages.web.SearchResultsPage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class SearchTest extends BaseWebTest {

    @Test(
            groups = "web",
            description = "Поиск книги возвращает страницу результатов с нужным произведением"
    )
    public void searchShouldReturnRelevantResults() {
        String query = "Pride and Prejudice";

        SearchResultsPage resultsPage = new HomePage(driver).open().search(query);

        Assert.assertTrue(
                resultsPage.getHeading().toLowerCase().contains(query.toLowerCase()),
                "Заголовок результатов должен содержать поисковый запрос"
        );
        Assert.assertTrue(
                resultsPage.getResultTitles().contains("Pride and Prejudice"),
                "В результатах поиска должна быть книга Pride and Prejudice"
        );
    }

    @DataProvider(name = "bookQueries")
    public Object[][] bookQueries() {
        return new Object[][] {
                {"Frankenstein", "Frankenstein; or, The modern Prometheus"},
                {"Moby Dick", "Moby Dick; Or, The Whale"},
                {"Sherlock Holmes", "The Adventures of Sherlock Holmes"}
        };
    }

    @Test(
            groups = "web",
            dataProvider = "bookQueries",
            description = "Поиск находит книгу для разных поисковых запросов"
    )
    public void searchShouldFindBookByQuery(String query, String expectedTitle) {
        SearchResultsPage resultsPage = new HomePage(driver).open().search(query);

        Assert.assertTrue(
                resultsPage.getResultTitles().contains(expectedTitle),
                "В результатах поиска по запросу '" + query + "' должна быть книга '" + expectedTitle + "'"
        );
    }

    @Test(
            groups = "web",
            description = "Поиск несуществующей книги показывает сообщение об отсутствии результатов"
    )
    public void searchWithUnknownQueryShouldShowNoResultsMessage() {
        String query = "zzzzqqqqxxxxnotfound";

        SearchResultsPage resultsPage = new HomePage(driver).open().search(query);

        Assert.assertTrue(
                resultsPage.getHeading().toLowerCase().contains(query),
                "Заголовок результатов должен содержать поисковый запрос"
        );
        Assert.assertEquals(
                resultsPage.getNoResultsMessage(),
                "No records found.",
                "Для неизвестного запроса должно отображаться сообщение об отсутствии результатов"
        );
    }
}
