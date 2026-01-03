package factory;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.URL;
import java.util.HashMap;

public class DriverFactory {

    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public static WebDriver getDriver() {
        return driver.get();
    }

    public static void initDriver(String runMode,
                                  String browser,
                                  String browserVersion,
                                  String os,
                                  String osVersion,
                                  String username,
                                  String accessKey) throws Exception {

        if (runMode.equalsIgnoreCase("local")) {
            initLocalDriver(browser);
        } else {
            initCloudDriver(browser, browserVersion, os, osVersion, username, accessKey);
        }
    }

    private static void initLocalDriver(String browser) {

        switch (browser.toLowerCase()) {

            case "chrome":
                WebDriverManager.chromedriver().setup();
                driver.set(new ChromeDriver());
                break;

            case "edge":
                WebDriverManager.edgedriver().setup();
                driver.set(new EdgeDriver());
                break;
        }
    }

    private static void initCloudDriver(String browser,
    									String browserVersion,
                                        String os,
                                        String osVersion,
                                        String username,
                                        String accessKey) throws Exception {

        HashMap<String, Object> ltOptions = new HashMap<>();
        ltOptions.put("user", username);
        ltOptions.put("accessKey", accessKey);
        ltOptions.put("build", "LamdaTest Selenium Advanced Certification");
        ltOptions.put("selenium_version", "4.39.0");
        ltOptions.put("w3c", true);
        ltOptions.put("video", true);
        ltOptions.put("screenshots", true);
        ltOptions.put("network", true);
        ltOptions.put("console", true);
        ltOptions.put("visual", true);

        URL gridURL = new URL(
                "https://" + username + ":" + accessKey + "@hub.lambdatest.com/wd/hub"
        );

        switch (browser.toLowerCase()) {

            case "chrome":
                ChromeOptions chrome = new ChromeOptions();
                chrome.setPlatformName(os + " " + osVersion);
                chrome.setBrowserVersion(browserVersion);
                chrome.setCapability("LT:Options", ltOptions);
                driver.set(new RemoteWebDriver(gridURL, chrome));
                break;

            case "edge":
                EdgeOptions edge = new EdgeOptions();
                edge.setPlatformName(os + " " + osVersion);
                edge.setBrowserVersion(browserVersion);
                edge.setCapability("LT:Options", ltOptions);
                driver.set(new RemoteWebDriver(gridURL, edge));
                break;
        }
    }

    public static void quitDriver() {
        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
        }
    }
}
