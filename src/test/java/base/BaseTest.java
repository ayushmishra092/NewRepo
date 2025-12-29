package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.*;

import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;

public class BaseTest {
    protected static WebDriver driver;
    private String browserType;
    private String appUrl;

    @BeforeClass(alwaysRun = true)
    public void setupClass() throws Exception {
        // Load config.properties
        String configPath = System.getProperty("user.dir") + File.separator + "config.properties";
        Properties props = new Properties();
        FileInputStream fis = new FileInputStream(configPath);
        props.load(fis);

        browserType = props.getProperty("browser").trim();
        appUrl = props.getProperty("url").trim();
    }

    @BeforeMethod
    public void setupMethod() {
       // WebDriver localDriver;
        if (browserType.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        } else if (browserType.equalsIgnoreCase("edge")) {
            driver = new EdgeDriver();
        } else {
            throw new RuntimeException("Unsupported browser: " + browserType);
        }
        driver.manage().window().maximize();
        driver.get(appUrl);
       // driver.set(localDriver);
    }

    public static WebDriver getDriver() {
        return driver;
    }

    @AfterMethod
    public void tearDownMethod() {
        if (driver != null) {
            driver.quit();
           // driver.remove();
        }
    }
}