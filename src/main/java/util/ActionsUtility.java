package util;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class ActionsUtility {

    public static Actions actions;

    public static void moveToElement(WebDriver driver, WebElement element){
        actions = new Actions(driver);
        actions.moveToElement(element).perform();
    }

    // Added action helper methods
    public static void click(WebDriver driver, WebElement element) {
        actions = new Actions(driver);
        actions.click(element).perform();
    }

    public static void clickAndHold(WebDriver driver, WebElement element) {
        actions = new Actions(driver);
        actions.clickAndHold(element).perform();
    }

    public static void doubleClick(WebDriver driver, WebElement element) {
        actions = new Actions(driver);
        actions.doubleClick(element).perform();
    }

    public static void contextClick(WebDriver driver, WebElement element) {
        actions = new Actions(driver);
        actions.contextClick(element).perform();
    }

    public static void dragAndDrop(WebDriver driver, WebElement source, WebElement target) {
        actions = new Actions(driver);
        actions.dragAndDrop(source, target).perform();
    }

    public static void dragAndDropBy(WebDriver driver, WebElement source, int xOffset, int yOffset) {
        actions = new Actions(driver);
        actions.dragAndDropBy(source, xOffset, yOffset).perform();
    }

    public static void moveByOffset(WebDriver driver, int xOffset, int yOffset) {
        actions = new Actions(driver);
        actions.moveByOffset(xOffset, yOffset).perform();
    }

    public static void moveToElement(WebDriver driver, WebElement element, int xOffset, int yOffset) {
        actions = new Actions(driver);
        actions.moveToElement(element, xOffset, yOffset).perform();
    }

    public static void release(WebDriver driver, WebElement element) {
        actions = new Actions(driver);
        actions.release(element).perform();
    }

    public static void sendKeys(WebDriver driver, WebElement element, CharSequence... keys) {
        actions = new Actions(driver);
        actions.sendKeys(element, keys).perform();
    }

    public static void sendKeys(WebDriver driver, CharSequence... keys) {
        actions = new Actions(driver);
        actions.sendKeys(keys).perform();
    }

    public static void keyDown(WebDriver driver, WebElement element, CharSequence key) {
        actions = new Actions(driver);
        actions.keyDown(element, key).perform();
    }

    public static void keyUp(WebDriver driver, WebElement element, CharSequence key) {
        actions = new Actions(driver);
        actions.keyUp(element, key).perform();
    }

}
