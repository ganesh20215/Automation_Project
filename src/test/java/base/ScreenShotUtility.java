package base;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenShotUtility extends BaseTest {

    public static void takeScreenShotForFailScript() {
        File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        String timeStamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
        String filePath = System.getProperty("user.dir") + "/src/main/resources/screenshot/FailScript_" + timeStamp+ ".png";
        try {
            Files.copy(srcFile.toPath(), new File(filePath).toPath());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
