package testcases;

import base.BaseTest;
import base.DataProviderUtils;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import util.PropertyUtility;

public class LoginTest extends BaseTest {

    @Test(dataProvider = "loginData", dataProviderClass = DataProviderUtils.class)
    public void verifyLoginWithValidCredential(String userName, String password) throws InterruptedException {
        SoftAssert sf = new SoftAssert();
        //homePage.setAcceptCookie();
        homePage.closeSecondAd();
        homePage.clickOnUserLogo();
        loginPage.setLogin(userName, password);
        Thread.sleep(3000);
        homePage.clickOnUserLogo();
        sf.assertEquals(myAccountPage.getTextOfMyAccount(), "MY PROFILE", "Text should be match");
        sf.assertAll();
    }
}
