package Testcases;

import Pages.*;
import org.testng.annotations.Test;
import util.CredentialUtils;

import java.io.IOException;

import static divers.DriverHolder.getDriver;
import static util.Utility.NameGenerator.generateRandomName;

public class TC01_Home extends Test_Base {
    P01_Homepage homepage;
    P03_Loginpage loginpage;
    P04_MyAccountpage myAccount;
    P06_Productpage product ;
    P07_CheckoutPage checkout;
    String firstname = generateRandomName();
    String lastname = generateRandomName();
    String Address1 ="cairo";
    String City = "cairo";
    String Postcode ="13732";
    String searchKeyword="HP LP3065";



    @Test(priority = 0,description = "clickonregisterionbutton")
public void ValidationRegisterionButton() throws InterruptedException {
    homepage=new P01_Homepage(getDriver());
    homepage.clickmyaccount();
    homepage.clickRegister();

}
    @Test(priority = 4, description = "Search for a product after login")
    public void SearchForProduct() throws InterruptedException, IOException {
        myAccount = new P04_MyAccountpage(getDriver());
        homepage =new P01_Homepage(getDriver());
        loginpage =new P03_Loginpage(getDriver());
        String email = CredentialUtils.getEmail();
        String password = CredentialUtils.getPassword();
        homepage.clickmyaccount();
        homepage.clickLogin();
        loginpage.Login(email,password);
        Thread.sleep(222);
        myAccount.searchForProduct(searchKeyword);
    }
    @Test(priority = 5,description = "CheckChangeCurrency")
    public void changeCurrencyRandomly() throws IOException, InterruptedException {
        P04_MyAccountpage accountPage = new P04_MyAccountpage(getDriver());
        homepage =new P01_Homepage(getDriver());
        loginpage =new P03_Loginpage(getDriver());
        String email = CredentialUtils.getEmail();
        String password = CredentialUtils.getPassword();
        homepage.clickmyaccount();
        homepage.clickLogin();
        loginpage.Login(email,password);
        Thread.sleep(3222);
        accountPage.chooseRandomCurrency();
    }
    @Test(priority = 6,description = "checkstyleCategory")
    public void testRandomCategoryAndSubcategory() throws IOException, InterruptedException {
        P05_CategoryPage categoryPage = new P05_CategoryPage(getDriver());
        homepage =new P01_Homepage(getDriver());
        loginpage =new P03_Loginpage(getDriver());
        String email = CredentialUtils.getEmail();
        String password = CredentialUtils.getPassword();
        homepage.clickmyaccount();
        homepage.clickLogin();
        loginpage.Login(email,password);
        Thread.sleep(3333);
        categoryPage.hoverAndClickRandomMainCategory();
    }
    @Test(priority = 7,description = "choicestyleCategoryandsub")
    public void testhoverAndClickRandomFromFirstThreeCategories() throws InterruptedException, IOException {
        P05_CategoryPage categoryPage = new P05_CategoryPage(getDriver());
        homepage =new P01_Homepage(getDriver());
        loginpage =new P03_Loginpage(getDriver());
        myAccount =new P04_MyAccountpage(getDriver());
        String email = CredentialUtils.getEmail();
        String password = CredentialUtils.getPassword();
        homepage.clickmyaccount();
        homepage.clickLogin();
        loginpage.Login(email,password);
        Thread.sleep(3333);
        categoryPage.hoverAndClickRandomFromFirstThreeCategories();
    }
    @Test(priority = 8,description= "CheckAddProducttowishlist")
    public void testAddtowishlist() throws InterruptedException, IOException {
        P06_Productpage product =new P06_Productpage(getDriver());
        homepage =new P01_Homepage(getDriver());
        loginpage =new P03_Loginpage(getDriver());
        String email = CredentialUtils.getEmail();
        String password = CredentialUtils.getPassword();
        homepage.clickmyaccount();
        homepage.clickLogin();
        loginpage.Login(email,password);
        product.Addtowishlist();
    }
    @Test(priority = 9,description= "CheckAddtocompar")
    public void testAddtocomparlist() throws InterruptedException, IOException {
        P06_Productpage product =new P06_Productpage(getDriver());
        homepage =new P01_Homepage(getDriver());
        loginpage=new P03_Loginpage(getDriver());
        String email = CredentialUtils.getEmail();
        String password = CredentialUtils.getPassword();
        homepage.clickmyaccount();
        homepage.clickLogin();
        loginpage.Login(email,password);
        product.CompareProduct();
    }
    @Test(priority = 10,description= "CheckAddtocart")
    public void testAddtocart() throws InterruptedException, IOException {
        P06_Productpage product =new P06_Productpage(getDriver());
        homepage =new P01_Homepage(getDriver());
        loginpage=new P03_Loginpage(getDriver());
        String email = CredentialUtils.getEmail();
        String password = CredentialUtils.getPassword();
        homepage.clickmyaccount();
        homepage.clickLogin();
        loginpage.Login(email,password);
        product.Addtocart();
    }
    @Test(priority =11,description = "Finishedcheclout ")
    public void validationCheckout() throws IOException, InterruptedException {
        homepage = new P01_Homepage(getDriver());
        loginpage = new P03_Loginpage(getDriver());
        product = new P06_Productpage(getDriver());
        checkout = new P07_CheckoutPage(getDriver());
        String email = CredentialUtils.getEmail();
        String password = CredentialUtils.getPassword();
        homepage.clickmyaccount();
        homepage.clickLogin();
        loginpage.Login(email, password);
        Thread.sleep(2000);
        product.Addtocart();
        checkout.Checkout_Options1(firstname, lastname, Address1, City, Postcode);
        checkout.Finish_Checkout();


    }

}
