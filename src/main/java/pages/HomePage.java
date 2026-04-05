package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import util.ActionsUtility;
import util.WaitUtility;
import util.WebElementsUtility;

import java.util.List;


public class HomePage {

    public WebDriver driver;

    @FindBy(id = "onetrust-accept-btn-handler")
    WebElement acceptCookie;

    @FindBy(xpath = "(//li[@class='icon-menu'])[2]")
    WebElement userLogo;

    @FindBy(xpath = "//ul[@class='submenu']//child::li")
    List<WebElement> allShopOption;

    @FindBy(xpath = "//div[text()='Shop']")
    WebElement shopOption;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void setAcceptCookie(){
        WaitUtility.waitUntilElementToBeClick(driver, acceptCookie);
    }

    public void clickOnUserLogo(){
        WaitUtility.waitUntilElementToBeClick(driver, userLogo);
    }

    public void closeSecondAd() throws InterruptedException {
        WebElement shadowHost = driver.findElement(By.cssSelector("div[class='mcforms-wrapper needsclick']"));
        Thread.sleep(2000);
        SearchContext shadowRoot = shadowHost.getShadowRoot();
        Thread.sleep(2000);
        shadowRoot.findElement(By.cssSelector("button[class=' animation-finished']")).click();
        Thread.sleep(2000);
    }

    public void selectShopOption(String option) throws InterruptedException {
        ActionsUtility.moveToElement(driver, shopOption);
        WebElementsUtility.iterateWebElements(allShopOption, option);
    }
}
