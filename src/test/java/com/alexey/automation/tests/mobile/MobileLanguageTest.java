package com.alexey.automation.tests.mobile;

import com.alexey.automation.pages.mobile.ArticleScreen;
import com.alexey.automation.pages.mobile.LanguagesScreen;
import com.alexey.automation.pages.mobile.MainScreen;
import com.alexey.automation.pages.mobile.SearchScreen;
import org.testng.Assert;
import org.testng.annotations.Test;

public class MobileLanguageTest extends BaseMobileTest {

    @Test(
            groups = "mobile",
            description = "Статья Appium переключается на испанский язык"
    )
    public void articleShouldSwitchToSpanishLanguage() {
        SearchScreen searchScreen = new MainScreen(driver)
                .waitForLoaded()
                .openSearch()
                .search("Appium");

        ArticleScreen articleScreen = searchScreen.openResult("Appium");

        LanguagesScreen languagesScreen = articleScreen.openLanguages();
        ArticleScreen translatedArticle = languagesScreen
                .selectLanguage("Español")
                .waitForText("herramienta de automatización");

        Assert.assertTrue(
                translatedArticle.isTextDisplayed("herramienta de automatización"),
                "После переключения языка должно отображаться испанское описание статьи"
        );
        Assert.assertTrue(
                translatedArticle.isTextDisplayed("Historia"),
                "После переключения языка должен отображаться раздел Historia"
        );
    }
}
