package listner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class IRetry_iml {

	@Test(retryAnalyzer = listner.iRetryAna.class)
	public void case1() {
		Assert.assertTrue(false);
		System.out.println("hlo");
	}

	@Test(retryAnalyzer = listner.iRetryAna.class)
	public void failedcase() {
		System.out.println("hlo friend");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		WebElement verify = driver.findElement(By.id("nav-logo-sprites"));
		Assert.assertTrue(verify.isDisplayed());
		driver.quit();
	}

}
