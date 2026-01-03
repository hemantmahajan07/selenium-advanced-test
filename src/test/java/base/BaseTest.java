package base;

import factory.DriverFactory;
import utils.WaitUtils;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.*;

public class BaseTest {

    public WebDriver driver;
    
    String username = System.getenv("LT_USERNAME");
    String accessKey = System.getenv("LT_ACCESS_KEY");
    
    protected WebDriverWait wait;
    
    @Parameters({"baseURL", "runMode", "browser", "browserVersion", "os", "osVersion"})
    @BeforeMethod
    public void setup(String baseURL,
    				  String runMode,
                      String browser,
                      String browserVersion,
                      String os,
                      String osVersion) throws Exception {

        DriverFactory.initDriver(
                runMode,
                browser,
                browserVersion,
                os,
                osVersion,
                username,
                accessKey
        );

        driver = DriverFactory.getDriver();
        driver.manage().window().maximize();
        
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        
        //Step 1
        driver.get(baseURL);
        
        //Step 2
        WaitUtils.waitForPageLoad(driver);
    }

    @AfterMethod
    public void tearDown() {
        //Step 14
        DriverFactory.quitDriver();
    }
}
