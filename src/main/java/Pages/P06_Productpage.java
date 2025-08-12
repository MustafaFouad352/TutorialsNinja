package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.PageFactory;

import javax.xml.xpath.XPath;

public class P06_Productpage {

    public P06_Productpage(WebDriver driver) {
        PageFactory.initElements(driver, this);

    }

    @FindBy(xpath = "//*[@id=\"menu\"]/div[2]/ul/li[1]/a")
    WebElement Desktop;
    @FindBy(xpath = "//*[@id=\"menu\"]/div[2]/ul/li[1]/div/a")
    WebElement Show_All;
    @FindBy(xpath = "//*[@id=\"content\"]/div[4]/div[3]/div/div[2]/div[2]/button[1]")
    WebElement Add_car;
    @FindBy(xpath = "//*[@id=\"content\"]/div[4]/div[3]/div/div[2]/div[2]/button[2]")
    WebElement Addwishlist;
    @FindBy(xpath = "//*[@id=\"content\"]/div[4]/div[3]/div/div[2]/div[2]/button[3]")
    WebElement comparetheproduct;
    @FindBy(xpath = "(//div/div)[14]")
    WebElement message_AddtoWishlist;
    @FindBy(xpath = "//*[@id=\"product-category\"]/div[1]")
    WebElement message_Productcomparetion;

    public void Addtocart() throws InterruptedException {
        Thread.sleep(3000);
        this.Desktop.click();
        Thread.sleep(2000);
        this.Show_All.click();
        Thread.sleep(3222);
        this.Add_car.click();
    }

    public void Addtowishlist() throws InterruptedException {
        Thread.sleep(3333);
        this.Desktop.click();
        Thread.sleep(3333);
        this.Show_All.click();
        Thread.sleep(3333);
        this.Addwishlist.click();
        Thread.sleep(3333);
        String messagewishlist = this.message_AddtoWishlist.getText();
        Thread.sleep(2000);
        System.out.println("messag="+messagewishlist);
    }
    public void CompareProduct() throws InterruptedException {
        Thread.sleep(2333);
        this.Desktop.click();
        Thread.sleep(3333);
        this.Show_All.click();
        Thread.sleep(3333);
        this.comparetheproduct.click();
        Thread.sleep(3333);
        String Message2= message_Productcomparetion.getAttribute(message_Productcomparetion.getText());
        Thread.sleep(2333);
        System.out.println(Message2);

}

}