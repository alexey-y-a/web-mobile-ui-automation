package com.alexey.automation.utils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class ScreenshotUtils {

    private static final Logger LOGGER = LoggerFactory.getLogger(ScreenshotUtils.class);
    private static final DateTimeFormatter TIMESTAMP_FORMAT = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
    private static final Path SCREENSHOT_DIR = Paths.get("target", "screenshots");

    private ScreenshotUtils() {
    }

    public static void takeScreenshot(WebDriver driver, String testName) {
        if (!(driver instanceof TakesScreenshot takesScreenshot)) {
            LOGGER.warn("Driver does not support screenshots for test {}", testName);
            return;
        }

        try {
            Files.createDirectories(SCREENSHOT_DIR);
            Path target = SCREENSHOT_DIR.resolve(
                    testName + "_" + LocalDateTime.now().format(TIMESTAMP_FORMAT) + ".png"
            );
            byte[] screenshot = takesScreenshot.getScreenshotAs(OutputType.BYTES);
            Files.write(target, screenshot);
            LOGGER.info("Screenshot saved: {}", target.toAbsolutePath());
        } catch (IOException e) {
            LOGGER.error("Failed to save screenshot for test {}", testName, e);
        }
    }
}
