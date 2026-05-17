package driver;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.net.URL;

public class BrowserStackDriverFactory {

    public static AppiumDriver createDriver() {

        try {

            UiAutomator2Options options = new UiAutomator2Options();

            options.setPlatformName("Android");
            options.setDeviceName("Samsung Galaxy S24");
            options.setPlatformVersion("14.0");
            options.setApp("bs://demo-app-id");

            options.setCapability("projectName", "Demo Mobile Framework");
            options.setCapability("buildName", "Regression Build");
            options.setCapability("sessionName", "Login Test");
            return new AndroidDriver(
                    new URL(
                            "https://dummy_user:dummy_key@hub.browserstack.com/wd/hub"
                    ),
                    options
            );

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}