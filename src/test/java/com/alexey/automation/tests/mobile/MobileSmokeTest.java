package com.alexey.automation.tests.mobile;

import com.alexey.automation.pages.mobile.MainScreen;
import org.testng.Assert;
import org.testng.annotations.Test;

public class MobileSmokeTest extends BaseMobileTest {

    @Test(
            groups = "mobile",
            description = "Приложение Wikipedia запускается и открывает главный экран"
    )
    public void appShouldLaunchAndShowMainScreen() {
        MainScreen mainScreen = new MainScreen(driver).waitForLoaded();

        Assert.assertEquals(
                driver.getCurrentPackage(),
                "org.wikipedia",
                "Должно быть активно приложение Wikipedia"
        );
        Assert.assertTrue(
                mainScreen.isHomeTabDisplayed(),
                "На главном экране должна быть вкладка Home"
        );
        Assert.assertTrue(
                mainScreen.isSearchTabDisplayed(),
                "На главном экране должна быть вкладка Search"
        );
    }
}
