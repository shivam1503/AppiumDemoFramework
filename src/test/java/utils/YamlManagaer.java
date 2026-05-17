package utils;

import org.openqa.selenium.By;
import org.yaml.snakeyaml.Yaml;

import java.io.InputStream;
import java.util.Map;

public class YamlManager {

    public static By getLocator(String page, String element) {

        Yaml yaml = new Yaml();

        InputStream inputStream =
                YamlManager.class.getClassLoader()
                        .getResourceAsStream("locators/" + page + ".yaml");

        Map<String, Object> data = yaml.load(inputStream);

        Map<String, String> locatorData =
                (Map<String, String>) data.get(element);

        String platform = ConfigManager.getProperty("platform");

        String locator = locatorData.get(platform);

        if (locator.startsWith("id=")) {
            return By.id(locator.replace("id=", ""));
        }

        return By.xpath(locator.replace("xpath=", ""));
    }
}