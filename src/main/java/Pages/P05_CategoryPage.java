package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

    public class P05_CategoryPage {
        WebDriver driver;
        Actions actions;

        public P05_CategoryPage(WebDriver driver) {
            PageFactory.initElements(driver, this);
            this.actions = new Actions(driver);
        }

        @FindBy(xpath = "//ul[@class='nav navbar-nav']/li")
        private List<WebElement> mainCategories;


        public void hoverAndClickRandomMainCategory() {
            if (mainCategories == null || mainCategories.isEmpty()) {
                throw new RuntimeException("No categories found!");
            }

            int randomIndex = ThreadLocalRandom.current().nextInt(mainCategories.size());
            WebElement selectedCategory = mainCategories.get(randomIndex);

            System.out.println("Selected category: " + selectedCategory.getText());

            actions.moveToElement(selectedCategory).click().build().perform();
        }
        public void hoverAndClickRandomFromFirstThreeCategories() throws InterruptedException {
            if (mainCategories == null || mainCategories.size()<3) {
                throw new RuntimeException("Less than 3 categories found!");
            }
            int randomIndex = ThreadLocalRandom.current().nextInt(3);
            WebElement selectedCategory = mainCategories.get(randomIndex);
            System.out.println("Hovering over:" + selectedCategory.getText());
            actions.moveToElement(selectedCategory).perform();
            Thread.sleep(1000);
            List<WebElement> subCategories = selectedCategory.findElements(By.xpath(".//div[@class='dropdown-menu']//a"));
            int subIndex = ThreadLocalRandom.current().nextInt(subCategories.size());
            WebElement chosenSub = subCategories.get(subIndex);
            System.out.println("Clicking subcategory: " + chosenSub.getText());
            chosenSub.click();
        }
        }



