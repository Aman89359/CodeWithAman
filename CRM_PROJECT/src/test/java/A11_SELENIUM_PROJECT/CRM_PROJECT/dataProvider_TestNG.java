package A11_SELENIUM_PROJECT.CRM_PROJECT;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import SauceWebsite.DataProviderPom;

public class dataProvider_TestNG {

//	    WebDriver driver;

	@Test(dataProvider = "getData")
	public void data_Provider(String userName, String passWord) throws IOException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.saucedemo.com/v1/");

		DataProviderPom dp = new DataProviderPom(driver);
		WebElement username = dp.getUn();
		WebElement pwd = dp.getPwd();
		WebElement loginbtn = dp.getLoginbtn();

		username.sendKeys(userName);
		pwd.sendKeys(passWord);
		loginbtn.click();
		driver.quit();
	}

	@DataProvider
	public Object[][] getData() {
		Object[][] credential = new Object[4][2];

		credential[0][0] = "standard_user";
		credential[0][1] = "secret_sauce";

		credential[1][0] = "locked_out_user";
		credential[1][1] = "secret_sauce";

		credential[2][0] = "problem_user";
		credential[2][1] = "secret_sauce";

		credential[3][0] = "performance_glitch_user";
		credential[3][1] = "secret_sauce";

		return credential;
	}
}
