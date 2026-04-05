package util;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class PropertyUtility {

    public static String getValue(String option){
        FileInputStream fp= null;
        Properties prop;

        try {
            fp = new FileInputStream(System.getProperty("user.dir") + "/src/main/resources/config.properties");
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }

        prop = new Properties();
        try {
            prop.load(fp);
        } catch (IOException e) {
            e.printStackTrace();
        }

        return prop.getProperty(option);
    }
}
