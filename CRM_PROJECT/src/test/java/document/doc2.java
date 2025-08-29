package document;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class doc2 {
	

	    public static void main(String[] args) throws InterruptedException, IOException {
	    	
	    	WebDriver driver = CommonDetails.Details();

	        // click on Documents 
	        driver.findElement(By.linkText("Documents")).click();

	        // click on add button
	        driver.findElement(By.xpath("//img[@alt='Create Document...']")).click();

	        // send data on Document name
	        WebElement title = driver.findElement(By.name("notes_title"));
	        title.sendKeys("Software Testing Course");
	       
	        // send data to notes SwithTo use krna hoga
	        WebElement note = driver.findElement(By.name("notecontent"));
	        note.click();
	        note.sendKeys("A Software Testing course trains students to evaluate and ensure the quality of software applications. It covers manual testing concepts like SDLC, STLC, test case design, defect reporting, and automation testing using tools such as Selenium, JUnit, TestNG, and Automation Frameworks.");

	        // select Download Type 
	        WebElement type = driver.findElement(By.name("filelocationtype"));
	        Select sel1 = new Select(type);
	        sel1.selectByValue("Internal");
	        
	        // upload file 
	        WebElement upload = driver.findElement(By.id("filename_I__"));
	        upload.sendKeys("\"C:\\Users\\Admin\\Pictures\\Screenshots\\Screenshot 2025-08-13 183026.png\"");
	        
	        //  Fetch Document name 
	        String Name = driver.findElement(By.id("dtlview_Title")).getAttribute("value");
	        
	        // click on save button 
	        driver.findElement(By.xpath("//input[@class='crmbutton small save']")).click();

	        // fetch product name for verification
	        String Pname = driver.findElement(By.id("dtlview_Product Name")).getText();

	        // check product name is correct or not
	        if(Name.equals(Pname)) {
	            System.out.println(" Document uploaded created: " + Pname);
	        } else {
	            System.out.println(" Document not Uploaded. Expected: " + Name + " | Found: " + Pname);
	        }

	        // Hover on logo and click Sign Out
	        Actions act = new Actions(driver);
	        WebElement logo = driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"));
	        act.moveToElement(logo).perform();
	        Thread.sleep(3000);
	        
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	       wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Sign Out"))).click();

	        Thread.sleep(2000);
	        driver.quit();
	    }
	}

