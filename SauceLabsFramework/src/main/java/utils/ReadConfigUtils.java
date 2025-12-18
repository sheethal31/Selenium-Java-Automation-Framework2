package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ReadConfigUtils {

    Properties properties;

    String filePath = "./resources/config.properties";

    public ReadConfigUtils() {
        properties = new Properties();
        try {
            FileInputStream fis = new FileInputStream(filePath);
            properties.load(fis);
        } catch (IOException e) {
            System.out.println("Config file not found or unable to load: " + e.getMessage());
        }
    }

    public String getProperty(String key) {
        return properties.getProperty(key);
    }

    public String getBaseURL() {
        return properties.getProperty("url");
    }

//    public String getBrowser() {
//        return properties.getProperty("browser");
//    }

    public String getUsername1() {
        return properties.getProperty("username1");
    }

    public String getUsername2() {
        return properties.getProperty("username2");
    }


    public String getPassword() {
        return properties.getProperty("password");
    }


    public String getSuccessMsg(){
        return properties.getProperty("SuccessMsg");
    }

    public String getFirstName() {
        return properties.getProperty("firstName");
    }

    public String getLastName() { return properties.getProperty("lastName");}

    public String getZipCode() {
        return properties.getProperty("zipCode");
    }



}
