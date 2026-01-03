package pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

public class InterationsPage {
	
	 @FindBy(css = "div[id='codeless_row'] h2[class='text-size-24 font-semibold m-2']")
	 private WebElement codelessAutomationRow;
	 
	 @FindBy(xpath = "//a[contains(text(),'Integrate Testing Whiz with LambdaTest')]")
	 private WebElement integrateTestingWhizLink;
	 
	 @FindBy(tagName = "h1")
	 private WebElement pageTitle;
	 
	 public InterationsPage(WebDriver driver) {
		 PageFactory.initElements(driver, this);
	 }
	 
	// Scroll into view
    public void scrollToCodelessAutomationRow(WebDriver driver) {
    	
    	((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView(true);", codelessAutomationRow);
    }
    
    public void clickOnIntegrateTestingWhizLink() {
    	integrateTestingWhizLink.click();
    }
    
    public String getPageTitle() {
    	return pageTitle.getText();
    }
    
    
}
