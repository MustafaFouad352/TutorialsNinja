package Testcases;

import Pages.P01_Homepage;
import Pages.P03_Loginpage;
import Pages.P06_Productpage;
import Pages.P07_CheckoutPage;
import org.testng.annotations.Test;
import util.CredentialUtils;

import java.io.IOException;

import static divers.DriverHolder.getDriver;
import static util.Utility.NameGenerator.generateRandomName;

/*public class TC05_CheckOut extends Test_Base{
   P01_Homepage homepage;
   P03_Loginpage loginpage;
   P06_Productpage product ;
   P07_CheckoutPage checkout;
    String firstname = generateRandomName();
    String lastname = generateRandomName();
    String Address1 ="cairo";
    String City = "cairo";
    String Postcode ="13732";
  @Test(priority=11,description ="firststepcheckout")
   public void validationlogincheckout() throws IOException, InterruptedException {
      homepage=new P01_Homepage(getDriver());
      loginpage=new P03_Loginpage(getDriver());
      product =new P06_Productpage(getDriver());
      checkout =new P07_CheckoutPage(getDriver());
      String email = CredentialUtils.getEmail();
      String password = CredentialUtils.getPassword();
      homepage.clickmyaccount();
      homepage.clickLogin();
      loginpage.Login(email,password);
      product.Addtocart();
      checkout.Checkout_Options1(firstname,lastname,Address1,City,Postcode);

  }
 /* @Test(priority =12,description = "secondstepincheclout ")
  vpublic void validationCheckout() throws IOException, InterruptedException {
          homepage=new P01_Homepage(getDriver());
          loginpage=new P03_Loginpage(getDriver());
          product =new P06_Productpage(getDriver());
          checkout =new P07_CheckoutPage(getDriver());
          String email = CredentialUtils.getEmail();
          String password = CredentialUtils.getPassword();
          homepage.clickmyaccount();
          homepage.clickLogin();
          loginpage.Login(email,password);
          product.Addtocart();
          checkout.Checkout_Options1(firstname,lastname,Address1,City,Postcode);
          checkout.Finish_Checkout();
  }
    @Test(priority =12,description = "finishCheckOut ")
    public void validationCheckout() throws IOException, InterruptedException {
        homepage=new P01_Homepage(getDriver());
        loginpage=new P03_Loginpage(getDriver());
        product =new P06_Productpage(getDriver());
        checkout =new P07_CheckoutPage(getDriver());
        String email = CredentialUtils.getEmail();
        String password = CredentialUtils.getPassword();
        homepage.clickmyaccount();
        homepage.clickLogin();
        loginpage.Login(email,password);
        product.Addtocart();
        checkout.Finish_Checkout();
    }
}*/
