package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutPage {

    AndroidDriver driver;
    WebDriverWait wait;

    public CheckoutPage(AndroidDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    private By firstName = AppiumBy.accessibilityId("test-First Name");
    private By lastName = AppiumBy.accessibilityId("test-Last Name");
    private By zipCode = AppiumBy.accessibilityId("test-Zip/Postal Code");
    private By continueBtn = AppiumBy.accessibilityId("test-CONTINUE");


    public void enterFirstName(String fname){
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstName)).sendKeys(fname);
    }

    public void enterLastName(String lname){
        wait.until(ExpectedConditions.visibilityOfElementLocated(lastName)).sendKeys(lname);
    }

    public void enterZipCode(String zip){
        wait.until(ExpectedConditions.visibilityOfElementLocated(zipCode)).sendKeys(zip);
    }

    public void clickContinue(){
        wait.until(ExpectedConditions.elementToBeClickable(continueBtn)).click();
    }

    public void fillCheckoutInfo(String fname, String lname, String zip){
        enterFirstName(fname);
        enterLastName(lname);
        enterZipCode(zip);
        clickContinue();
    }
}