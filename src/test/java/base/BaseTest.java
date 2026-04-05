package base;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import pages.*;
import testbase.WebTestBase;

public class BaseTest extends WebTestBase {

    public HomePage homePage;
    public LoginPage loginPage;
    public MyAccountPage myAccountPage;
    public SelfRegisterPage selfRegisterPage;
    public ForgotPasswordPage forgotPasswordPage;
    public ProductCategoryPage productCategoryPage;

    @BeforeMethod
    public void setUp() {
        initialisation();
        homePage = new HomePage(driver);
        loginPage = new LoginPage(driver);
        myAccountPage = new MyAccountPage(driver);
        selfRegisterPage = new SelfRegisterPage(driver);
        forgotPasswordPage = new ForgotPasswordPage(driver);
        productCategoryPage = new ProductCategoryPage(driver);
    }


    @AfterMethod
    public void tearDown() {
        driver.close();
    }
}
