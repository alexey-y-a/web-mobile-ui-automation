package com.alexey.automation.drivers;

import com.alexey.automation.config.ConfigReader;
import io.github.bonigarcia.wdm.WebDriverManager;
import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public final class WebDriverFactory {

    private static final String WINDOW_SIZE = "--window-size=1440,1000";

    private WebDriverFactory() {
    }

    public static WebDriver create() {
        String browser = ConfigReader.get("web.browser").toLowerCase();
        boolean headless = ConfigReader.getBoolean("web.headless");

        WebDriver driver = switch (browser) {
            case "chrome" -> createChromeDriver(headless);
            case "firefox" -> createFirefoxDriver(headless);
            default -> throw new IllegalArgumentException("Unsupported browser: " + browser);
        };

        int timeoutSeconds = ConfigReader.getInt("web.timeout.seconds");
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(timeoutSeconds));
        driver.manage().timeouts().scriptTimeout(Duration.ofSeconds(timeoutSeconds));
        driver.manage().timeouts().implicitlyWait(Duration.ZERO);

        return driver;
    }

    private static WebDriver createChromeDriver(boolean headless) {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments(WINDOW_SIZE);
        if (headless) {
            options.addArguments("--headless=new");
        }

        return new ChromeDriver(options);
    }

    private static WebDriver createFirefoxDriver(boolean headless) {
        WebDriverManager.firefoxdriver().setup();

        FirefoxOptions options = new FirefoxOptions();
        options.addArguments("--width=1440", "--height=1000");
        if (headless) {
            options.addArguments("--headless");
        }

        return new FirefoxDriver(options);
    }
}
