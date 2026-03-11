package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductListPage {

	AndroidDriver driver;
	WebDriverWait wait;

	public ProductListPage(AndroidDriver driver) {
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	}

	By firstProduct = AppiumBy
			.xpath("//android.widget.TextView[@content-desc='test-Item title' and @text='Sauce Labs Backpack']");
	By productList = AppiumBy.xpath("//android.widget.TextView[@content-desc='test-Item title']");

	public boolean isProductListPageDisplayed() {

		return wait.until(ExpectedConditions.visibilityOfElementLocated(productList)).isDisplayed();
	}

	public ProductDetailsPage openFirstProduct() {

		wait.until(ExpectedConditions.visibilityOfElementLocated(firstProduct)).click();

		return new ProductDetailsPage(driver);
	}
}