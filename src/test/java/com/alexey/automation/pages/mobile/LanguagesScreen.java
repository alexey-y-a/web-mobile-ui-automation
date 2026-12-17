package com.alexey.automation.pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class LanguagesScreen extends BaseMobilePage {

    private static final By ALL_LANGUAGES = By.xpath("//*[@text='All languages']");

    public LanguagesScreen(AndroidDriver driver) {
        super(driver);
    }

    public LanguagesScreen waitForLoaded() {
        waitForVisible(ALL_LANGUAGES);
        return this;
    }

    public ArticleScreen selectLanguage(String language) {
        By languageRow = By.xpath("//android.widget.TextView[@text='" + language + "']/..");
        click(languageRow);
        return new ArticleScreen(driver);
    }
}
