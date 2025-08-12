package Testcases;

import Pages.P01_Homepage;
import Pages.P02_Registerpage;
import org.testng.Assert;
import org.testng.annotations.Test;
import util.CredentialUtils;

import java.io.IOException;

import static divers.DriverHolder.getDriver;
import static util.Utility.EmailGenerator.generateRandomEmail;
import static util.Utility.NameGenerator.generateRandomName;
import static util.Utility.PasswordGenerator.generateRandomPassword;
import static util.Utility.generateRandomPhoneNumber;

public class TC02_Register extends Test_Base {
    P01_Homepage homepage;
    P02_Registerpage register;

    String firstname = generateRandomName();
    String lastname = generateRandomName();
    String email = generateRandomEmail();
    String phone_number = generateRandomPhoneNumber();
    String password = generateRandomPassword(12);
    String confirm_password = password;

    @Test(priority = 1, description = "Registration with valid data")
    public void checkregistrationwithvaliddata_p() throws InterruptedException, IOException {
        homepage = new P01_Homepage(getDriver());
        register = new P02_Registerpage(getDriver());
        homepage.clickmyaccount();
        Thread.sleep(2500);
        homepage.clickRegister();
        Thread.sleep(2500);
        register.RegisterNewAccount(firstname, lastname, email, phone_number, password, confirm_password);
        Thread.sleep(2500);
        CredentialUtils.writeEmailandPassword(email, password);
        Assert.assertEquals(getDriver().getCurrentUrl(),"https://tutorialsninja.com/demo/index.php?route=account/success","done");
    }

}
