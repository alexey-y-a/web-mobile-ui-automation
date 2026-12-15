package com.alexey.automation.tests.web;

import com.alexey.automation.pages.web.BookPage;
import com.alexey.automation.pages.web.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BookPageTest extends BaseWebTest {

    @Test(
            groups = "web",
            description = "Книга открывается из результатов поиска и содержит основные данные"
    )
    public void openBookFromSearchResultsShouldShowBookDetails() {
        BookPage bookPage = new HomePage(driver)
                .open()
                .search("Pride and Prejudice")
                .openBook("Pride and Prejudice");

        Assert.assertEquals(
                bookPage.getBookTitle(),
                "Pride and Prejudice by Jane Austen",
                "На странице книги должен отображаться заголовок с названием и автором"
        );
        Assert.assertEquals(
                bookPage.getDownloadHeading(),
                "Download for free",
                "На странице книги должен быть раздел скачивания"
        );
    }
}
