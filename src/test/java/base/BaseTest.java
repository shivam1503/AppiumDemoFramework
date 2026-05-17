package base;

import com.demo.framework.driver.DriverFactory;
import driver.DriverManager;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    @BeforeMethod
    public void setup() {
        DriverManager.setDriver(
                DriverFactory.initializeDriver()
        );
    }

    @AfterMethod
    public void tearDown() {
        DriverManager.quitDriver();
    }
}