package driver;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.net.URL;

public class AndroidDriverFactory {

    public static AppiumDriver createDriver() {

        try {

            UiAutomator2Options options = new UiAutomator2Options();

            options.setPlatformName("Android");
            options.setAutomationName("UiAutomator2");
            options.setDeviceName("Android Emulator");
            options.setAppPackage("com.demo.mobile");
            options.setAppActivity("com.demo.mobile.MainActivity");
            options.setNoReset(true);

            return new AndroidDriver(new URL("http://127.0.0.1:4723"),
                    options
            );

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}