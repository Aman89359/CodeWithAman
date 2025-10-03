package types_of_Execution;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class demo5 {

	@Test(groups = "smoke")
	public void case5() throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");

		System.out.println("Hello AMAN");
		Reporter.log("Hello D ");
		driver.quit();
	}

	@Test(groups = "reg")
	public void case6() {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");

		System.out.println("Hello AMAN");
		Reporter.log("Hello E ");
		driver.quit();

	}

	@Test(groups = "reg")
	public void case7() {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");

		System.out.println("Hello AMAN");
		Reporter.log("Hello F ");

		driver.quit();
	}

}