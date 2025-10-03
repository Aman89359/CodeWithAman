package types_of_Execution;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class demo4 {
	
		
	
	
	@Test(groups = "smoke")
	public void case8() throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");

		System.out.println("Hello AMAN");
		Reporter.log("Hello A ");
		driver.quit();
	}

	@Test(groups = "reg")
	public void case9() {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");

		System.out.println("Hello AMAN");
		Reporter.log("Hello B ");
		driver.quit();

	}

	@Test(groups = "smoke")
	public void case10() {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");

		System.out.println("Hello AMAN");
		Reporter.log("Hello C ");

		driver.quit();
	}

}
