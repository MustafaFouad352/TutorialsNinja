package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.PageFactory;

public class P01_Homepage {

    public P01_Homepage(WebDriver driver) {
        PageFactory.initElements(driver,this);
    }

    @FindBy(xpath ="//*[@id=\"top-links\"]/ul/li[2]/a")
    WebElement myaccount ;
    @FindBy(xpath ="//ul/li/a[text()=\"Register\"]")
    WebElement Register ;
    @FindBy(xpath ="//ul/li/a[text()=\"Login\"]")
    WebElement login ;
    @FindBy(xpath ="(//ul/li/a)[7]")
    WebElement logout ;
    @FindBy(xpath ="(//div/a)[8]")
    WebElement forgetpassword;


    public void clickmyaccount() throws InterruptedException {
        myaccount.click();
    }
    public void clickRegister() throws InterruptedException {
        Register.click();
    }
    public void clickLogin() throws InterruptedException {
        login.click();
    }
    public void clicklogout() throws InterruptedException {
        logout.click();
    }
    public void clickforgetpassword() throws InterruptedException {
        forgetpassword.click();
    }
}