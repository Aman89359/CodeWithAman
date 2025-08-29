package A11_SELENIUM_PROJECT.CRM_PROJECT;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class vTiger_Project {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://www.naukri.com/nlogin/login?URL=//www.naukri.com/mnjuser/profile?id=&altresid");
	
	driver.findElement(By.id("register_Layer")).click();
	driver.findElement(By.xpath("//*[@id=\"root\"]/div/div/div[2]/div/div/div[1]/form/div[2]/div[4]/div[2]/div[1]")).click();
	WebElement up = driver.findElement(By.linkText("Upload Resume"));
	up.sendKeys("\"C:\\Users\\Admin\\Pictures\\Screenshots\\Screenshot 2025-08-13 183026.png\"");
	
	
	
	
	
	Thread.sleep(5000);
}
}
