package appiumTests;

import base.BaseTest;
import pages.LoginPage;
import com.demo.framework.utils.JsonManager;
import org.testng.annotations.Test;

public class LoginSmokeTest extends BaseTest {

    @Test
    public void verifyUserCanLogin() throws Exception {

        LoginPage loginPage = new LoginPage();

        loginPage.login(
                JsonManager.getData("loginData", "validUser.username"),
                JsonManager.getData("loginData", "validUser.password")
        );
    }
}