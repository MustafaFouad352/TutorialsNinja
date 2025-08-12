package Testcases;

import Pages.P01_Homepage;
import Pages.P03_Loginpage;
import org.testng.annotations.Test;
import util.CredentialUtils;

import java.io.IOException;

import static divers.DriverHolder.getDriver;

public class TC03_Login extends Test_Base {
     P01_Homepage homepage;
     P03_Loginpage loginpage;

     @Test(priority = 2)
     public void checkloginwithvalidemailandpassword() throws InterruptedException, IOException {
          homepage = new P01_Homepage(getDriver());
          loginpage = new P03_Loginpage(getDriver());
          String email = CredentialUtils.getEmail();
          String password = CredentialUtils.getPassword();
       /*   homepage.clickmyaccount();
          Thread.sleep(3000);
          homepage.clicklogout();
          Thread.sleep(2000);*/
          homepage.clickmyaccount();
          Thread.sleep(3000);
          homepage.clicklogout();
          Thread.sleep(3000);
          homepage.clickmyaccount();
          Thread.sleep(3000);
          homepage.clickLogin();
          Thread.sleep(3000);
          loginpage.Login(email, password);
          Thread.sleep(4000);
     }

     @Test(priority = 3, description = "Check forget password functionality")
     public void checkforgetpasswordwithvalidemail() throws InterruptedException, IOException {
          homepage = new P01_Homepage(getDriver());
          loginpage = new P03_Loginpage(getDriver());
          String email = CredentialUtils.getEmail();
          String password = CredentialUtils.getPassword();
          homepage.clickmyaccount();
          Thread.sleep(3000);
          homepage.clickLogin();
          Thread.sleep(3000);
          loginpage.Login(email, password);
          Thread.sleep(3000);
          homepage.clickmyaccount();
          Thread.sleep(3000);
          homepage.clicklogout();
          Thread.sleep(3000);
          homepage.clickforgetpassword();
          loginpage.forgetpassword(email);
     }
}
