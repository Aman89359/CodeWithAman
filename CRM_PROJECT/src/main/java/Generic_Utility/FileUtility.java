package Generic_Utility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class FileUtility {
	
	
	public WebDriver Details() throws IOException{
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
		return driver;
	}
	public String getDataFromPropertiesFile(String key) throws IOException {

		FileInputStream fis = new FileInputStream(
				"C:\\\\Users\\\\Admin\\\\eclipse-workspace\\\\CRM_PROJECT\\\\src\\\\main\\\\resources\\\\commands.properties");
		Properties pObj = new Properties();
		pObj.load(fis);
		String value = pObj.getProperty(key);
		return value;

	}

	public String getStringDataFromExcelFile(String Sheetname, int rowNum, int CellName)
			throws EncryptedDocumentException, IOException {
		FileInputStream fis2 = new FileInputStream(
				"\"C:\\\\Users\\\\Admin\\\\eclipse-workspace\\\\CRM_PROJECT\\\\src\\\\main\\\\resources\\\\Organization.xlsx\"");
		Workbook wb = WorkbookFactory.create(fis2);
		Sheet sh = wb.getSheet(Sheetname);
		String value = sh.getRow(rowNum).getCell(CellName).getStringCellValue();
		return value;

	}

	public int getNumericDataFromExcelFile(String Sheetname, int rowNum, int CellName)
			throws EncryptedDocumentException, IOException {
		FileInputStream fis2 = new FileInputStream(
				"\"C:\\\\Users\\\\Admin\\\\eclipse-workspace\\\\CRM_PROJECT\\\\src\\\\main\\\\resources\\\\Organization.xlsx\"");
		Workbook wb = WorkbookFactory.create(fis2);
		Sheet sh = wb.getSheet(Sheetname);
		int value = (int) sh.getRow(rowNum).getCell(CellName).getNumericCellValue();
		return value;
	}

	public boolean getBooleanDataFromExcelFile(String Sheetname, int rowNum, int CellName)
			throws EncryptedDocumentException, IOException {
		FileInputStream fis3 = new FileInputStream(
				"\"C:\\\\Users\\\\Admin\\\\eclipse-workspace\\\\CRM_PROJECT\\\\src\\\\main\\\\resources\\\\Organization.xlsx\"");
		Workbook wb = WorkbookFactory.create(fis3);
		Sheet sh = wb.getSheet(Sheetname);
		boolean value = sh.getRow(rowNum).getCell(CellName).getBooleanCellValue();
		return value;
	}
		
//		public static void main(String[] args) throws EncryptedDocumentException, IOException {
//			FileUtility fileUtil = new FileUtility();
//			int value1 = fileUtil.getNumericDataFromExcelFile("Org", 1, 1);
//			System.out.println(value1);
//		}
	}

