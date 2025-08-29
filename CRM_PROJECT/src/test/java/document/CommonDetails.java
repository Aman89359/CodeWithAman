package document;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class CommonDetails {
	public static WebDriver Details() throws IOException {
//    	For properties file details fetch
		FileInputStream fis = new FileInputStream(
				"C:\\Users\\Admin\\eclipse-workspace\\CRM_PROJECT\\src\\main\\resources\\commands.properties");
		Properties pObj = new Properties();
		pObj.load(fis);


		String BROWSER = pObj.getProperty("bro");
		String URL = pObj.getProperty("url");
		String USERNAME = pObj.getProperty("un");
		String PASSWORD = pObj.getProperty("pwd");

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

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(URL);

		WebElement UN = driver.findElement(By.name("user_name"));
		UN.sendKeys(USERNAME);

		WebElement Pwd = driver.findElement(By.name("user_password"));
		Pwd.sendKeys(PASSWORD);

		driver.findElement(By.id("submitButton")).click();

		return driver;
	}
}