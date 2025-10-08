package day6_24092025;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Logout_ORHM {
	WebDriver driver;
	
	public Logout_ORHM(WebDriver driver) {
		this.driver=driver;
	}
	
	//Repository
	
	By profile=By.className("oxd-userdropdown-name");
	By logout=By.linkText("Logout");
	
	//Methods
	
	public void clickOnProfile() {
		driver.findElement(profile).click();
	}
	
	public void clickOnLogout() {
		driver.findElement(logout).click();
	}

}
