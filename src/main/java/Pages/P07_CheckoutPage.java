package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import util.Utility;

public class P07_CheckoutPage {
public P07_CheckoutPage(WebDriver driver) {
    PageFactory.initElements(driver, this);
}

    @FindBy(xpath ="(//div/button)[7]")
    WebElement AddCartButton ;
    @FindBy(xpath ="//*[@id=\"cart\"]/button")
    WebElement showitem;
    @FindBy(xpath ="(//strong/i)[2]")
    WebElement Checkout;
    @FindBy(xpath ="(//div/input)[2]")
    WebElement firstname;
    @FindBy(xpath ="(//div/input)[3]")
    WebElement lastname;
    @FindBy(xpath ="(//div/input)[5]")
    WebElement Address1;
    @FindBy(xpath ="(//div/input)[7]")
    WebElement City;
    @FindBy(xpath ="(//div/input)[8]")
    WebElement Postcode;
    @FindBy(xpath ="(//div/select)[1]")
    private WebElement countryDropdown;
    @FindBy(xpath ="//*[@id=\"input-payment-zone\"]")
    private WebElement RigonDropdown;
    @FindBy(xpath ="(//div/input)[9]")
    WebElement ContinueButton;
    @FindBy(xpath ="//input[@id=\"button-shipping-address\"]")
    WebElement ContinueButton2;
    @FindBy(xpath ="//input[@id=\"button-shipping-method\"]")
    WebElement ContinueButton3;
    @FindBy(xpath ="(//div/input)[18]")
    WebElement ContinueButton4;
    @FindBy(xpath ="(//div/input)[19]")
    WebElement Checkbox5;
    @FindBy(xpath ="(//div/input)[20]")
    WebElement ContinueButton5;
    @FindBy(xpath ="(//div/input)[21]")
    WebElement ContinueButton6;
    @FindBy(xpath ="(//div/a)[5]")
    WebElement ContinueButton7;


        public void chooseRandomCountryAndAddress() throws InterruptedException {
            Utility.ElementUtils.selectRandomOption(countryDropdown);
            Thread.sleep(2333);
            Utility.ElementUtils.selectRandomOption(RigonDropdown);
        }


    public void Checkout_Options1 (String firstname,String lastname,String Address1 ,String City,String Postcode) throws InterruptedException {
        Thread.sleep(3333);
        this.AddCartButton.click();
        Thread.sleep(3333);
        this.showitem.click();
        Thread.sleep(3333);
        this.Checkout.click();
        Thread.sleep(3333);
        this.firstname.sendKeys(firstname);
        this.lastname.sendKeys(lastname);
        this.Address1.sendKeys(Address1);
        this.City.sendKeys(City);
        this.Postcode.sendKeys(Postcode);
        Thread.sleep(1333);
        this.chooseRandomCountryAndAddress();
        Thread.sleep(3333);
        this.ContinueButton.click();
        Thread.sleep(3333);

    }
    public void Finish_Checkout() throws InterruptedException {
        Thread.sleep(3333);
        this.ContinueButton2.click();
        Thread.sleep(3333);
        this.ContinueButton3.click();
        Thread.sleep(3333);
        this.Checkbox5.click();
        Thread.sleep(2333);
        this.ContinueButton5.click();
        Thread.sleep(3333);
        this.ContinueButton6.click();
        Thread.sleep(3333);
        this.ContinueButton7.click();
    }
   /* public void Finish_Checkout1() throws InterruptedException {
        Thread.sleep(3333);
        this.AddCartButton.click();
        Thread.sleep(3333);
        this.showitem.click();
        Thread.sleep(3333);
        this.Checkout.click();
        Thread.sleep(3333);
        this.ContinueButton2.click();
        Thread.sleep(3333);
        this.ContinueButton3.click();
        Thread.sleep(3333);
        this.ContinueButton4.click();
        Thread.sleep(3333);
        this.Checkbox5.click();
        Thread.sleep(2333);
        this.ContinueButton5.click();
        Thread.sleep(3333);
        this.ContinueButton6.click();
        Thread.sleep(3333);
        this.ContinueButton7.click();
    }*/
}
