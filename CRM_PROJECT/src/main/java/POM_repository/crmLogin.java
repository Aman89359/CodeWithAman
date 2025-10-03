package POM_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class crmLogin {
	public crmLogin(WebDriver driver) {
		PageFactory.initElements(driver,this);
		
		}
		@FindBy(name = "user_name")
		private WebElement un;

		@FindBy(name = "user_password")
		private WebElement pwd;
		
		@FindBy(id = "submitButton")
		private WebElement loginbtn;

		public WebElement getUn() {
			return un;
		}

		public WebElement getPwd() {
			return pwd;
		}

		public WebElement getLoginbtn() {
			return loginbtn;
		}
		
//		Buisness Utility
		
		public void loginToCRM(String username, String password) {
			getUn().sendKeys(username);
			getPwd().sendKeys(password);
			getLoginbtn().click();
		}

}
