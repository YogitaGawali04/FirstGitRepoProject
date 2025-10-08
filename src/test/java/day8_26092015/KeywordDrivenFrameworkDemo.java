package day8_26092015;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import day6_24092025.Login_ORHM_usingPageFactory;
import day6_24092025.Logout_ORHM;

public class KeywordDrivenFrameworkDemo {

	public static void main(String[] args) throws IOException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

		Login_ORHM_usingPageFactory lin = new Login_ORHM_usingPageFactory(driver);
		Logout_ORHM lout = new Logout_ORHM(driver);
		
		String filePath = "C:\\Users\\Lenovo\\Documents\\GrowSkillIT\\Selenium\\TestData.xlsx";

		FileInputStream fis = new FileInputStream(filePath);
		XSSFWorkbook workbook = new XSSFWorkbook(fis);
		XSSFSheet sheet = workbook.getSheet("Keyword");
		int rows = sheet.getLastRowNum();
		System.out.println("Total number of rows in the sheet: " + rows);
		
		for (int i = 1; i <= rows; i++) {
			XSSFRow row = sheet.getRow(i);
			XSSFCell key = row.getCell(1);
			System.out.println("Keyword: "+key);
			
			switch(key.toString()) {
			
			case "url":
				lin.url();
				System.out.println("url keyword is matching");
				break;
				
			case "enterUserName":
				lin.enterUsername("Admin");
				System.out.println("enterUserName keyword is matching");
				break;
				
			case "enterPassword":
				lin.enterPassword("admin123");
				System.out.println("enterPassword keyword is matching");
				break;
				
			case "clickOnLoginBtn":
				lin.clickOnLoginBtn();
				System.out.println("clickOnLoginBtn keyword is matching");
				break;
				
			case "clickOnProfile":
				lout.clickOnProfile();
				System.out.println("clickOnProfile keyword is matching");
				break;
				
			case "clickOnLogoutLink": 
				lout.clickOnLogout();
				System.out.println("clickOnLogoutLink keyword is matching");
				break;
				
			default:
				System.out.println("Invalid Keyword");	
				break;
			}
		}

	}

}
