package com.demo.framework.utils;

import com.demo.framework.driver.DriverManager;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;

public class ScreenshotUtils {

    public static void captureScreenshot(String testName) {

        try {

            File source = ((TakesScreenshot)
                    DriverManager.getDriver())
                    .getScreenshotAs(OutputType.FILE);

            File destination = new File(
                    "screenshots/" + testName + ".png"
            );
            FileUtils.copyFile(source, destination);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}