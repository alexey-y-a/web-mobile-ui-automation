package com.alexey.automation.tests.web;

import com.alexey.automation.pages.web.BookshelfPage;
import com.alexey.automation.pages.web.CategoriesPage;
import com.alexey.automation.pages.web.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CatalogNavigationTest extends BaseWebTest {

    @Test(
            groups = "web",
            description = "Переход из главного меню в категорию British Literature открывает список книг"
    )
    public void mainCategoriesShouldOpenBritishLiterature() {
        CategoriesPage categoriesPage = new HomePage(driver).open().openCategories();

        Assert.assertEquals(
                categoriesPage.getHeading(),
                "Main Categories",
                "Должна открыться страница Main Categories"
        );

        BookshelfPage bookshelfPage = categoriesPage.openCategory("British Literature");

        Assert.assertEquals(
                bookshelfPage.getHeading(),
                "Books in Category: British Literature",
                "Должна открыться страница категории British Literature"
        );
        Assert.assertTrue(
                bookshelfPage.getBookTitles().contains("Pride and Prejudice"),
                "В категории British Literature должна быть книга Pride and Prejudice"
        );
    }
}
