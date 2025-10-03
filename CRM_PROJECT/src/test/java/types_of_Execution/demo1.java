package types_of_Execution;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class demo1 {
	@Test
	public void case1() throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		
		System.out.println("hello friend");
		Reporter.log("hello friends");
		
		Thread.sleep(5000);
		driver.quit();

	}
	
}
