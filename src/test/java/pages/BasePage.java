package pages;

import driver.DriverManager;
import org.openqa.selenium.By;

public class BasePage {

    public void click(By locator) {
        DriverManager.getDriver().findElement(locator).click();
    }

    public void type(By locator, String text) {
        DriverManager.getDriver().findElement(locator).sendKeys(text);
    }

    public String getText(By locator) {
        return DriverManager.getDriver().findElement(locator).getText();
    }
}