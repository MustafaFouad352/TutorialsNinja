package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class P04_MyAccountpage {

    WebDriver driver;

    public P04_MyAccountpage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
    @FindBy(xpath = "//*[@id='search']/input")
    WebElement searchInput;

    @FindBy(xpath = "//*[@id='search']/span/button")
    WebElement searchButton;

    @FindBy(xpath = "//*[@id='form-currency']/div/button")
    WebElement changeCurrency;


    @FindBy(xpath = "//*[@id='form-currency']/div/button")
    private WebElement currencyDropdownButton;


    @FindBy(xpath = "//*[@id='form-currency']//ul/li/button")
    private List<WebElement> currencyOptions;

    public void searchForProduct(String searchinput){
       this.searchInput.sendKeys(searchinput);
       this.searchButton.click();
    }

    public void openCurrencyDropdown() {
        currencyDropdownButton.click();
    }


    public void chooseRandomCurrency() {
        openCurrencyDropdown();

        if (currencyOptions == null || currencyOptions.isEmpty()) {
            throw new RuntimeException("No currencies found in dropdown!");
        }

        int randomIndex = ThreadLocalRandom.current().nextInt(currencyOptions.size());
        WebElement selectedCurrency = currencyOptions.get(randomIndex);

        System.out.println("Selected currency: " + selectedCurrency.getText());
        selectedCurrency.click();
    }
}
