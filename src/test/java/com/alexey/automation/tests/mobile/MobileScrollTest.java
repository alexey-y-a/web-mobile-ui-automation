package com.alexey.automation.tests.mobile;

import com.alexey.automation.pages.mobile.ArticleScreen;
import com.alexey.automation.pages.mobile.MainScreen;
import com.alexey.automation.pages.mobile.SearchScreen;
import org.testng.Assert;
import org.testng.annotations.Test;

public class MobileScrollTest extends BaseMobileTest {

    @Test(
            groups = "mobile",
            description = "Статья Appium прокручивается до раздела References"
    )
    public void articleShouldScrollToReferencesSection() {
        SearchScreen searchScreen = new MainScreen(driver)
                .waitForLoaded()
                .openSearch()
                .search("Appium");

        ArticleScreen articleScreen = searchScreen
                .openResult("Appium")
                .scrollToText("References");

        Assert.assertTrue(
                articleScreen.isTextDisplayed("References"),
                "После прокрутки должен быть виден раздел References"
        );
    }
}
