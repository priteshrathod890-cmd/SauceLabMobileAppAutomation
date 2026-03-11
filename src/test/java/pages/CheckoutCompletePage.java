package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutCompletePage {

	AndroidDriver driver;
	WebDriverWait wait;

	public CheckoutCompletePage(AndroidDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	}

	By checkoutCompletePage = AppiumBy.accessibilityId("test-CHECKOUT: COMPLETE!");
	By orderStatusMessage = By.xpath("//android.widget.TextView[contains(@text,'THANK YOU')]");
	By backToHomeBtn = AppiumBy.accessibilityId("test-BACK HOME");

	public boolean isOrderConfirmationDisplayed() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(checkoutCompletePage)).isDisplayed();
	}

	public String getOrderStatusMessage() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(orderStatusMessage)).getText();
	}

	public void clickBackToHome() {
		wait.until(ExpectedConditions.elementToBeClickable(backToHomeBtn)).click();
	}
}