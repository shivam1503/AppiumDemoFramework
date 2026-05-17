package pages;

import pages.BasePage;
import utils.YamlManager;
import org.openqa.selenium.By;

public class LoginPage extends BasePage {

    private final By usernameField =
            YamlManager.getLocator("login_page", "usernameField");

    private final By passwordField =
            YamlManager.getLocator("login_page", "passwordField");

    private final By loginButton =
            YamlManager.getLocator("login_page", "loginButton");

    public void login(String username, String password) {

        type(usernameField, username);
        type(passwordField, password);
        click(loginButton);
    }
}