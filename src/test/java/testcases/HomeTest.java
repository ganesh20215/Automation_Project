package testcases;

import base.BaseTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import util.PropertyUtility;

public class HomeTest extends BaseTest {


    @Test
    public void verifyShopOption() throws InterruptedException {
        SoftAssert sf = new SoftAssert();
        homePage.setAcceptCookie();
        homePage.closeSecondAd();
        homePage.selectShopOption(PropertyUtility.getValue("option"));
        sf.assertTrue(productCategoryPage.displayShopElement(PropertyUtility.getValue("textOption")));
    }
}
