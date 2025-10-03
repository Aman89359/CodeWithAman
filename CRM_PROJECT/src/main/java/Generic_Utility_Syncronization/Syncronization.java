package Generic_Utility_Syncronization;

import java.time.Duration;

import java.util.function.Function;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Syncronization {

	 WebDriver driver;
	WebDriverWait wait;
	int timeInSeconds;

	// Constructor
	public Syncronization(WebDriver driver, int timeInSeconds) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(timeInSeconds));
		this.timeInSeconds=timeInSeconds;
	}

	// 1. Implicit Wait (applied globally)
	public  void setImplicitWait(int timeInSeconds) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(timeInSeconds));
	}

	// 2. Explicit Wait - Wait for element to be visible
	public WebElement waitForElementToBeVisible(By locator, int timeInSeconds) {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}

	// 3. Explicit Wait - Wait for element to be clickable
	public WebElement waitForElementToBeClickable(By locator, int timeInSeconds) {
		return wait.until(ExpectedConditions.elementToBeClickable(locator));
	}

	// 4. Explicit Wait - Wait for title to contain text
	public boolean waitForTitleContains(String Title, int timeInSeconds) {
		return wait.until(ExpectedConditions.titleContains(Title));
	}

	// 5. Fluent Wait - Customized wait for a condition
	public WebElement fluentWait(final By locator, int timeoutInSeconds, int pollingInMillis) {
		Wait<WebDriver> wait = new FluentWait<>(driver).withTimeout(Duration.ofSeconds(timeoutInSeconds))
				.pollingEvery(Duration.ofMillis(pollingInMillis)).ignoring(NoSuchElementException.class);

		return wait.until(new Function<WebDriver, WebElement>() {
			public WebElement apply(WebDriver driver) {
				return driver.findElement(locator);
			}
		});
	}
}
