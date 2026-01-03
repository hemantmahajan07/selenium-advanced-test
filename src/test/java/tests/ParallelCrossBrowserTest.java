package tests;

import base.BaseTest;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import pages.BlogPage;
import pages.HomePage;
import pages.InterationsPage;

public class ParallelCrossBrowserTest extends BaseTest {

	@Parameters({ "os"})
    @Test(timeOut = 20000)
    public void seleniumAdvancedScenario(String os){
		
    	HomePage homePage = new HomePage(driver);
    	InterationsPage interationsPage = new InterationsPage(driver);
    	BlogPage blogPage = new BlogPage(driver);
  
    	// Step 3
    	homePage.scrollToExploreIntegrations(driver, wait);
        
    	// Step 4
    	homePage.clickOnExploreAllIntegrationsLink(driver, os, wait);
        
    	// Step 5
        Set<String> windowHandles = driver.getWindowHandles();
        List<String> windowList = new ArrayList<>(windowHandles);
        System.out.println("Window Handles:");
        windowList.forEach(System.out::println);
        
        String parentWindowHandle = windowList.get(0);
        String childWindowHandle  = windowList.get(1);
        
        Assert.assertEquals(windowList.size(), 2,"Expected exactly two browser windows");

        // Switch to new tab
        driver.switchTo().window(childWindowHandle);

        // Step 6️ Verify URL
        String expectedUrl = "https://www.lambdatest.com/integrations";
        String actualUrl = driver.getCurrentUrl();
        Assert.assertEquals(actualUrl, expectedUrl, "Integration page URL mismatch");
        
        // Step 7
        interationsPage.scrollToCodelessAutomationRow(driver);
        
        // Step 8
        interationsPage.clickOnIntegrateTestingWhizLink();
        
        // Step 9
        String expectedPageTitle = "TestingWhiz Integration With LambdaTest";
        Assert.assertEquals(interationsPage.getPageTitle(), expectedPageTitle, "TestingWhiz Integration page title mismatch");
        
        // Step 10
        driver.switchTo().window(childWindowHandle);
        driver.close();
        driver.switchTo().window(parentWindowHandle);
        
        // Step 11
        int windowCount = driver.getWindowHandles().size();
        System.out.println("Current window count: " + windowCount);
        
        // Step 12
        driver.get("https://www.lambdatest.com/blog");
        
        // Step 13
        blogPage.clickOnCommunityLinkLink();
        String expectedURL = "https://community.lambdatest.com/";
        Assert.assertEquals(driver.getCurrentUrl(), expectedURL, "Community URL mismatch");
	        
    }
}

