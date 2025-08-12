package Pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class P03_Loginpage {

    public P03_Loginpage(WebDriver driver){
        PageFactory.initElements(driver,this);


    }
    @FindBy(xpath = "(//div/input)[2]")
    WebElement E_mailAddress;
    @FindBy(xpath = "(//div/input)[3]")
    WebElement Password;
    @FindBy(xpath = "(//input)[6]")
    WebElement loginButton;
    @FindBy(xpath = "//*[@id=\"input-email\"]")
    WebElement E_mail_Address;
    @FindBy(xpath = "//form/div/div[2]/input")
    WebElement sendContinue;
    @FindBy(xpath = "//*[@id=\"account-login\"]/div[1]")
    WebElement textsucssful;
    /////////////////////////////////////
    public void Login (String E_mail,String Password ){
        this.E_mail_Address.sendKeys(E_mail);
        this.Password.sendKeys(Password);
        this.loginButton.click();
    }
    public void forgetpassword (String E_mail_Address ) throws InterruptedException {
        this.E_mail_Address.sendKeys(E_mail_Address);
        this.sendContinue.click();
        Thread.sleep(3333);
        this.textsucssful.getText();
        Thread.sleep(3333);
    }
    public class DataReader {
        public static String getEmail() throws IOException {
            FileInputStream in = new FileInputStream("src/test/resources/testdata.properties");
            Properties props = new Properties();
            props.load(in);
            return props.getProperty("email");
        }

        public static String getPassword() throws IOException {
            FileInputStream in = new FileInputStream("src/test/resources/testdata.properties");
            Properties props = new Properties();
            props.load(in);
            return props.getProperty("password");
        }
    }

}
