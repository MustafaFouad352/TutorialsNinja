package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

 public class P02_Registerpage {
  P01_Homepage homepage;
  P02_Registerpage register;
    public P02_Registerpage (WebDriver driver){
        PageFactory.initElements(driver,this);
    }
    @FindBy(xpath ="(//div/input)[2]")
    WebElement FirstName;
    @FindBy(xpath ="(//div/input)[3]")
    WebElement lastName;
    @FindBy(xpath ="(//div/input)[4]")
    WebElement E_mail;
    @FindBy(xpath ="(//div/input)[5]")
    WebElement telephone;
    @FindBy(xpath ="(//div/input)[6]")
    WebElement Password;
    @FindBy(xpath ="(//div/input)[7]")
    WebElement ConfirmPassword;
    @FindBy(xpath ="(//div/input)[8]")
    WebElement condition;
    @FindBy(xpath ="(//div/input)[9]")
    WebElement continueButton;
     @FindBy(xpath ="(//ul/li/a)[7]")
     WebElement logout;


    public void RegisterNewAccount(String FirstName ,String lastName,String email ,String telephone,String Password,String ConfirmPassword) {
        this.FirstName.sendKeys(FirstName);
        this.lastName.sendKeys(lastName);
        this.E_mail.sendKeys(email);
        this.telephone.sendKeys(telephone);
        this.Password.sendKeys(Password);
        this.ConfirmPassword.sendKeys(ConfirmPassword);
        this.condition.click();
        this.continueButton.click();




    }






}
