package Testcases;

import Pages.P01_Homepage;
import Pages.P03_Loginpage;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;
import util.CredentialUtils;

import java.io.IOException;

import static divers.DriverFactory.getNewInstance;
import static divers.DriverHolder.getDriver;
import static divers.DriverHolder.setDriver;

public class Test_Base {
    @Parameters("browser")
    @BeforeTest
    public void setupdriver(String browser) {
        setDriver(getNewInstance(browser));
        getDriver().manage().window().maximize();
        getDriver().get("https://tutorialsninja.com/demo/");
    }

    @AfterTest
    public void tearndown() {
        if (getDriver() != null) {
            getDriver().quit();
        }
    }

}
