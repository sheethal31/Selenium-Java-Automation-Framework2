package testComponents;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.ReadConfigUtils;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class BaseTest {

    public WebDriver driver;
    public ReadConfigUtils readConfigUtils;

    @BeforeMethod
    public void setUp() {

        //issue regarding change password pop up

        ChromeOptions options = new ChromeOptions();
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("profile.password_manager_leak_detection",false);
        prefs.put("profile.credentials_enable_service",false);
        options.setExperimentalOption("prefs",prefs);
        //  WebDriverManager.chromedriver().setup();

         driver = new ChromeDriver(options);
         driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
         readConfigUtils = new ReadConfigUtils();
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}

