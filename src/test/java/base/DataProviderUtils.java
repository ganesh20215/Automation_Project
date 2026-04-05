package base;

import org.testng.annotations.DataProvider;
import util.ExcelReaderUtility;

public class DataProviderUtils extends BaseTest{

    @DataProvider(name = "loginData")
    public static Object[][] getData(){
        return ExcelReaderUtility.readExcelData(System.getProperty("user.dir") + "/src/main/resources/testdata/TestData.xlsx", "loginData");
    }
}
