package day7_25092025;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import day6_24092025.Login_ORHM_usingPageFactory;
import day6_24092025.Logout_ORHM;

public class DataDrivenFrameworkDemo {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

		Login_ORHM_usingPageFactory lin = new Login_ORHM_usingPageFactory(driver);
		Logout_ORHM lout = new Logout_ORHM(driver);

		lin.url();

		String filePath = "C:\\Users\\Lenovo\\Documents\\GrowSkillIT\\Selenium\\TestData.xlsx";

		FileInputStream fis = new FileInputStream(filePath);
		XSSFWorkbook workbook = new XSSFWorkbook(fis);
		XSSFSheet sheet = workbook.getSheet("Data");
		int rows = sheet.getLastRowNum();
		System.out.println("Total number of rows in the sheet: " + rows);

		for (int i = 1; i <= rows; i++) {
			XSSFRow row = sheet.getRow(i);
			XSSFCell un = row.getCell(0);
			XSSFCell pass = row.getCell(1);
			XSSFCell result=row.createCell(2);
			XSSFCell err=row.createCell(3);

			System.out.println("Username ----> " + un + "      Password ------> " + pass);
			try {
				lin.enterUsername(un.toString());
				lin.enterPassword(pass.toString());
				lin.clickOnLoginBtn();
				lout.clickOnProfile();
				lout.clickOnLogout();
				System.out.println("Valid Data");
				result.setCellValue("Valid Data");
				err.setCellValue("NA");
				
			} catch (Exception e) {
				String errorMessage=driver.findElement(By.xpath("//div[@id='app']/descendant::p[1]")).getText();
				System.out.println("Invalid Data");
				result.setCellValue("Invalid Data");
				err.setCellValue(errorMessage);
			}

		}

		fis.close();
		FileOutputStream fos=new FileOutputStream(filePath);
		workbook.write(fos);

	}

}
