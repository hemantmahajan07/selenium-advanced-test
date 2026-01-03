package listeners;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.testng.*;

public class LambdaTestListener implements ITestListener {

    @Override
    public void onTestSuccess(ITestResult result) {
        updateStatus(result, true);
    }

    @Override
    public void onTestFailure(ITestResult result) {
        updateStatus(result, false);
    }

    private void updateStatus(ITestResult result, boolean status) {
        Object testClass = result.getInstance();
        WebDriver driver = ((base.BaseTest) testClass).driver;

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("lambda-status=" + (status ? "passed" : "failed"));
        
    }
}
