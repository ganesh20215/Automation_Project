package testbase;

import constant.Browsers;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import userexception.InvalidBrowserSelection;
import util.PropertyUtility;

public class WebTestBase {

    public static WebDriver driver;

    public void initialisation() {
        String browserName = PropertyUtility.getValue("browser");
        if (browserName.equalsIgnoreCase(Browsers.CHROME.getCode())) {
            driver = new ChromeDriver();
        } else if (browserName.equalsIgnoreCase(Browsers.FIREFOX.getCode())) {
            driver = new FirefoxDriver();
        } else if (browserName.equalsIgnoreCase(Browsers.EDGE.getCode())) {
            driver = new EdgeDriver();
        } else {
            throw new InvalidBrowserSelection("Please select correct browser name" +
                    "ex. chrome, firefox, edge");
        }
        driver.get(PropertyUtility.getValue("url"));
        driver.manage().window().maximize();
    }
}
