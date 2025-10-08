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

public class HybridFrameworkDemo {

	public static void main(String[] args) throws IOException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

		Login_ORHM_usingPageFactory lin = new Login_ORHM_usingPageFactory(driver);
		Logout_ORHM lout = new Logout_ORHM(driver);
		
		String filePath = "C:\\Users\\Lenovo\\Documents\\GrowSkillIT\\Selenium\\TestData.xlsx";

		FileInputStream fis = new FileInputStream(filePath);
		XSSFWorkbook workbook = new XSSFWorkbook(fis);
		XSSFSheet dataSheet = workbook.getSheet("Data");
		XSSFSheet keySheet = workbook.getSheet("Keyword");
		int dataRows = dataSheet.getLastRowNum();
		int keyRows=keySheet.getLastRowNum();
		System.out.println("Total number of rows in the Data sheet: " + dataRows);
		System.out.println("Total number of rows in the Keyword sheet: " + keyRows);
		
		for (int dr = 1; dr <= dataRows; dr++) {
			XSSFRow dRow = dataSheet.getRow(dr);
			XSSFCell un = dRow.getCell(0);
			XSSFCell pass = dRow.getCell(1);
			
			System.out.println("Username ----> " + un + "      Password ------> " + pass);
			try {
			for (int kr = 1; kr <= keyRows; kr++) {
				XSSFRow kRow = keySheet.getRow(kr);
				XSSFCell key = kRow.getCell(1);
				System.out.println("Keyword: "+key);
				
				switch(key.toString()) {
				
				case "url":
					lin.url();
					System.out.println("url keyword is matching");
					break;
					
				case "enterUserName":
					lin.enterUsername(un.toString());
					System.out.println("enterUserName keyword is matching");
					break;
					
				case "enterPassword":
					lin.enterPassword(pass.toString());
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
			System.out.println("Data is Valid");
			}catch(Exception e) {
				System.out.println("Data is Invalid");
			}
			
		}
		fis.close();
		
	}
}
