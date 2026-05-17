package com.demo.framework.driver;

import com.demo.framework.utils.ConfigManager;
import driver.AndroidDriverFactory;
import io.appium.java_client.AppiumDriver;

public class DriverFactory {

    public static AppiumDriver initializeDriver() {

        String platform = ConfigManager.getProperty("platform");
        String execution = ConfigManager.getProperty("execution");

        if (execution.equalsIgnoreCase("cloud")) {
            return BrowserStackDriverFactory.createDriver();
        }

        if (platform.equalsIgnoreCase("android")) {
            return AndroidDriverFactory.createDriver();
        }

        return IOSDriverFactory.createDriver();
    }
}