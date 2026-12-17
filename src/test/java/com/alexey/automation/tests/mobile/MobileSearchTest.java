package com.alexey.automation.tests.mobile;

import com.alexey.automation.pages.mobile.MainScreen;
import com.alexey.automation.pages.mobile.SearchScreen;
import org.testng.Assert;
import org.testng.annotations.Test;

public class MobileSearchTest extends BaseMobileTest {

    @Test(
            groups = "mobile",
            description = "Поиск статьи Appium в Wikipedia показывает подходящий результат"
    )
    public void searchShouldShowMatchingArticle() {
        SearchScreen searchScreen = new MainScreen(driver)
                .waitForLoaded()
                .openSearch()
                .search("Appium");

        Assert.assertTrue(
                searchScreen.isResultDisplayed("Appium"),
                "В результатах поиска должна отображаться статья Appium"
        );
    }
}
