package LoginFacebook_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import POM_repository.loginPage;

public class Login {
public static  void main(String[] args) throws InterruptedException {
	WebDriver driver= new ChromeDriver();
	driver.get("https://www.facebook.com/");
	
	loginPage lp = new loginPage(driver);
	WebElement username = lp.getUn();
	WebElement pwd =lp.getPwd();
	WebElement loginbtn = lp.getLoginbtn();
	
	username.sendKeys("Username");
	pwd.sendKeys("manager");
	loginbtn.click();
	
	Thread.sleep(5000);
	driver.quit();
}
}
 