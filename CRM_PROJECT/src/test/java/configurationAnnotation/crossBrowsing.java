package configurationAnnotation;

import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

public class crossBrowsing {
	@BeforeSuite
	public void connecting() {
		Reporter.log("Database connectivity + Report",true);

	}

	@BeforeTest
	public void precondition() {
		Reporter.log("preconditions",true);

	}

	@BeforeClass
	public void openBrowser() {
		Reporter.log("open browser",true);
	}

	@BeforeMethod
	public void login() {
		Reporter.log("login",true);

	}

	@AfterMethod
	public void logout() {
		Reporter.log("logout",true);

	}

	@AfterClass
	public void close() {
		Reporter.log("close the browser",true);
	}
	
	@AfterTest
	public void postcondition() {
		Reporter.log("postcondition after test",true);
	}
	
	@AfterSuite
	public void disconnecting() {
		Reporter.log("Disconnect Database connectivity + Backup",true);
	}
}
