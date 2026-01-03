package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class BlogPage {
	
	 @FindBy(css = "a[href='https://community.lambdatest.com/']")
	 private WebElement communityLink;
	 
    public BlogPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
    
    public void clickOnCommunityLinkLink() {
    	communityLink.click();
    }
}
