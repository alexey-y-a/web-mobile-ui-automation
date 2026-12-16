package com.alexey.automation.drivers;

import com.alexey.automation.config.ConfigReader;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public final class MobileDriverFactory {

    private MobileDriverFactory() {
    }

    public static AndroidDriver create() {
        String serverUrl = ConfigReader.get("appium.server.url");

        UiAutomator2Options options = new UiAutomator2Options()
                .setPlatformName(ConfigReader.get("mobile.platform.name"))
                .setAutomationName(ConfigReader.get("mobile.automation.name"))
                .setDeviceName(ConfigReader.get("mobile.device.name"))
                .setPlatformVersion(ConfigReader.get("mobile.platform.version"))
                .setAppPackage(ConfigReader.get("mobile.app.package"))
                .setAppActivity(ConfigReader.get("mobile.app.activity"))
                .setNoReset(ConfigReader.getBoolean("mobile.no.reset"))
                .setAutoGrantPermissions(true)
                .setNewCommandTimeout(Duration.ofSeconds(ConfigReader.getInt("mobile.timeout.seconds")))
                .setUiautomator2ServerInstallTimeout(Duration.ofSeconds(120));

        try {
            return new AndroidDriver(new URL(serverUrl), options);
        } catch (MalformedURLException e) {
            throw new IllegalStateException("Invalid Appium server URL: " + serverUrl, e);
        }
    }
}
