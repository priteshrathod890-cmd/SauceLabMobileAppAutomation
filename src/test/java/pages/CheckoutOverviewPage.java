package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutOverviewPage {

	AndroidDriver driver;
	WebDriverWait wait;

	public CheckoutOverviewPage(AndroidDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}

	private final By overviewPage = AppiumBy.accessibilityId("test-CHECKOUT: OVERVIEW");
	private final By productName = By
			.xpath("//android.view.ViewGroup[@content-desc='test-Description']/android.widget.TextView[1]");

	private final By productPrice = By
			.xpath("//android.view.ViewGroup[@content-desc='test-Price']/android.widget.TextView");
	private final By finishBtn = AppiumBy.accessibilityId("test-FINISH");

	public boolean isOverviewPageDisplayed() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(overviewPage)).isDisplayed();
	}

	public String getProductName() {

		wait.until(ExpectedConditions.visibilityOfElementLocated(overviewPage));

		return wait.until(ExpectedConditions.visibilityOfElementLocated(productName)).getText().trim();
	}

	public String getProductPrice() {

		wait.until(ExpectedConditions.visibilityOfElementLocated(overviewPage));

		return wait.until(ExpectedConditions.visibilityOfElementLocated(productPrice)).getText().trim();
	}

	public boolean validateProductDetails(String expectedName, String expectedPrice) {

		String actualName = getProductName();
		String actualPrice = getProductPrice();

		return actualName.equals(expectedName) && actualPrice.equals(expectedPrice);
	}

	// Scroll until Finish Button is visible
	public void scrollToFinish() {

		driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true))"
				+ ".scrollIntoView(new UiSelector().description(\"test-FINISH\"));"));
	}

	public void clickFinish() {

		scrollToFinish();

		wait.until(ExpectedConditions.elementToBeClickable(finishBtn)).click();
	}

}