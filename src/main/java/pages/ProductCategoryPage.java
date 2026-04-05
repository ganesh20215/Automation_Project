package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import util.WebElementsUtility;

public class ProductCategoryPage {

    public WebDriver driver;

    public ProductCategoryPage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public boolean displayShopElement(String text){
        String element = String.format("//h1[text()='%s']", text);
        WebElement textOption = driver.findElement(By.xpath(element));

        return WebElementsUtility.elementIsDisplayed(driver, textOption);
    }
}
