package com.alexey.automation.tests.mobile;

import com.alexey.automation.pages.mobile.ArticleScreen;
import com.alexey.automation.pages.mobile.MainScreen;
import com.alexey.automation.pages.mobile.SearchScreen;
import org.testng.Assert;
import org.testng.annotations.Test;

public class MobileArticleTest extends BaseMobileTest {

    @Test(
            groups = "mobile",
            description = "Статья Appium открывается из результатов поиска и содержит заголовок"
    )
    public void articleShouldOpenWithExpectedTitle() {
        SearchScreen searchScreen = new MainScreen(driver)
                .waitForLoaded()
                .openSearch()
                .search("Appium");

        ArticleScreen articleScreen = searchScreen.openResult("Appium");

        Assert.assertTrue(
                articleScreen.isTitleDisplayed("Appium"),
                "На странице статьи должен отображаться заголовок Appium"
        );
        Assert.assertTrue(
                articleScreen.isTextDisplayed("Automation for Apps"),
                "На странице статьи должно отображаться описание Automation for Apps"
        );
    }
}
