package Excel_Program;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import document.CommonDetails;

public class Program1 {
public static void main(String[] args) throws IOException, InterruptedException {
	WebDriver driver = CommonDetails.Details();
	
	
	
//	int lastRow = sh.getLastRowNum();
//	System.out.println(lastRow);
//	for (int i = 1; i <= lastRow; i++) {
//	String v1 = sh.getRow(0).getCell(0).getStringCellValue();
//	String v2 = sh.getRow(0).getCell(0).getStringCellValue();
//	String v3 = sh.getRow(0).getCell(0).getStringCellValue();
//	System.out.println(v1);
//	System.out.println(v2);
//	System.out.println(v3);
	
//	For Excel File Details fetch
	FileInputStream fis1 = new FileInputStream(
			"C:\\Users\\Admin\\eclipse-workspace\\CRM_PROJECT\\src\\main\\resources\\Organization.xlsx");
	Workbook wb = WorkbookFactory.create(fis1);
	Sheet sh = wb.getSheet("aman");
	
	String org = sh.getRow(8).getCell(0).getStringCellValue() + (int) (Math.random() * 9999);
	System.out.println(org);
	
	
	 driver.findElement(By.linkText("Organizations")).click();
     driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
     WebElement OrgName = driver.findElement(By.name("accountname"));
     OrgName.sendKeys(org);
     driver .findElement(By.cssSelector("input[style='width:74%;']")).sendKeys("Chrome");
     
     driver.findElement(By.id("phone")).sendKeys("1234567890");
     driver.findElement(By.id("otherphone")).sendKeys("9874562312");
     
     
     WebElement rating = driver.findElement(By.name("rating"));
     Select sel = new Select(rating);
     sel.selectByIndex(2);
     
     WebElement industry = driver.findElement(By.name("industry"));
     Select sel1 = new Select(industry);
     sel1.selectByIndex(11);
     
//     For Save
     driver.findElement(By.cssSelector("input[type='button']")).click();
     
//      for verification
     String Orname = driver.findElement(By.id("dtlview_Organization Name")).getText();
     System.out.println(Orname);
     if(Orname.equals(org)) {
    	
    	 System.out.println("Organization " +org+ " is Created Successfully!!!" );
    	 
     }else {
    	 System.out.println("Organization " +org+ " is not Created Succefully!!!");
     }
 Actions act = new Actions(driver);
 WebElement sign = driver.findElement(By.cssSelector("img[style='padding: 0px;padding-left:5px']"));
 act.moveToElement(sign).build().perform();
 driver.findElement(By.linkText("Sign Out"));
     
     
     

     
     Thread.sleep(2000);
	 driver.quit();
	
	
	
		
		
	}
}


