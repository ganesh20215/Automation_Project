package util;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class WebElementsUtility {

    public static boolean elementIsDisplayed(WebDriver driver, WebElement element){
        WaitUtility.waitUntilElementToBeVisible(driver, element);
        return element.isDisplayed();
    }

    public static String getTextOfElement(WebDriver driver, WebElement element){
        WaitUtility.waitUntilElementToBeVisible(driver, element);
        return element.getText();
    }

    public static void iterateWebElements(List<WebElement> elementList, String option) throws InterruptedException {
        for (WebElement e : elementList){
            Thread.sleep(2000);
            if (e.getText().equalsIgnoreCase(option)){
                e.click();
                break;
            }
        }
    }
}
