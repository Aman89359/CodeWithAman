package A11_SELENIUM_PROJECT.CRM_PROJECT;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import Generic_Utility.FileUtility;
import Generic_Utility.webDriverUtility;
import POM_repository.loginPage;

public class vTiger_Project {
	@Test
	public void OrgName() throws InterruptedException, IOException {
		FileUtility fu = new FileUtility();
		String BROWSER = fu.getDataFromPropertiesFile("bro");
		String URL = fu.getDataFromPropertiesFile("url");
		String UserName = fu.getDataFromPropertiesFile("un");
		String PassWord = fu.getDataFromPropertiesFile("pwd");

		WebDriver driver = null;
		if (BROWSER.equals("chrome")) {
			driver = new ChromeDriver();
		} else if (BROWSER.equals("edge")) {
			driver = new EdgeDriver();
		} else if (BROWSER.equals("firefox")) {
			driver = new FirefoxDriver();
		} else {
			driver = new ChromeDriver();
		}
		webDriverUtility WDUtility = new webDriverUtility(driver);
		
		driver.get(URL);
		WDUtility.maximizeWindow();
		WDUtility.implicit();

//	login
		loginPage cp = new loginPage(driver);
		WebElement username = cp.getUn();
		WebElement pwd = cp.getPwd();
		WebElement loginbtn = cp.getLoginbtn();

		username.sendKeys(UserName);
		pwd.sendKeys(PassWord);
		loginbtn.click();

		Thread.sleep(5000);
		driver.quit();
	}
}
