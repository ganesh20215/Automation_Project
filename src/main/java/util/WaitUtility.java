package util;

import constant.Waits;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitUtility {

    public static WebDriverWait wait;

    public static void waitUntilElementToBeClick(WebDriver driver, WebElement element) {
        wait = new WebDriverWait(driver, Duration.ofSeconds(Waits.EXPLICIT_WAIT.getCode()));
        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
    }

    public static void waitUntilElementToBeVisible(WebDriver driver, WebElement element) {
        wait = new WebDriverWait(driver, Duration.ofSeconds(Waits.EXPLICIT_WAIT.getCode()));
        wait.until(ExpectedConditions.visibilityOf(element));
    }
}
