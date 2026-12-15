package com.alexey.automation.tests.web;

import com.alexey.automation.pages.web.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePageTest extends BaseWebTest {

    @Test(
            groups = "web",
            description = "Главная страница Project Gutenberg открывается и содержит основные элементы"
    )
    public void homePageShouldDisplayMainElements() {
        HomePage homePage = new HomePage(driver).open();

        Assert.assertTrue(
                homePage.getTitle().contains("Project Gutenberg"),
                "Заголовок страницы должен содержать Project Gutenberg"
        );
        Assert.assertTrue(
                homePage.isLogoDisplayed(),
                "Логотип Project Gutenberg должен быть виден"
        );
        Assert.assertTrue(
                homePage.isSearchFormDisplayed(),
                "Форма быстрого поиска должна быть видна"
        );
        Assert.assertTrue(
                homePage.getSlogan().startsWith("Project Gutenberg is a library of"),
                "На главной странице должен отображаться слоган библиотеки"
        );
        Assert.assertTrue(
                homePage.isMainCategoriesLinkDisplayed(),
                "Ссылка Main Categories должна быть видна"
        );
    }
}
