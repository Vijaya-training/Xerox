package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import testBase.TestBase;

public class Dashboardpage {

	private By Admintab= By.xpath("//span[text()='Admin']"); 
	WebDriver driver;
	public Dashboardpage(WebDriver driver){
		this.driver = driver;
	}
	
	private By userDropdown= By.name("username");
	private By password= By.name("password");
	
	
	
	public void enterusername(String usernamrval) {
		System.out.println("Dshboard PAge");
	}
	
	public void veriyAdmin() {
		driver.findElement(Admintab).isDisplayed();
	}
}