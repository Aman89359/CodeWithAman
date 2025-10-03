package types_of_Execution;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class demo3 {
	
	@Test
	public void case3() throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		
		System.out.println("Hello Pankaj");
		Reporter.log("Hello Pankaj ji");
		
		Thread.sleep(5000);
		driver.quit();
	}
}
