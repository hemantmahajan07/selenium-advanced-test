package pages;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utils.WaitUtils;

public class HomePage {

	@FindBy( linkText = "Explore all Integrations" )
    private WebElement exploreAllIntegrationsLink;

    public HomePage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    // Scroll into view
    public void scrollToExploreIntegrations(WebDriver driver, WebDriverWait wait) {
    	
    	((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView(true);", exploreAllIntegrationsLink);
    	
    	WaitUtils.waitForElementVisible(driver, exploreAllIntegrationsLink);
    	WaitUtils.scrollToElementCenter(driver, exploreAllIntegrationsLink);
    }


    public void clickOnExploreAllIntegrationsLink(WebDriver driver, String os, WebDriverWait wait) {
    	
    	Keys modifierKey = os.contains("mac") ? Keys.COMMAND : Keys.CONTROL;

        // Click and open in new tab
    	Actions actions = new Actions(driver);
        actions.keyDown(modifierKey)
               .click(exploreAllIntegrationsLink)
               .keyUp(modifierKey)
               .perform();
        
    }

}

