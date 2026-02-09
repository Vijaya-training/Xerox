package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import testBase.TestBase;

public class Loginpage {

	WebDriver driver;
	
	public Loginpage(WebDriver driver)
	{
		this.driver=driver;
	}
	
	private By username= By.name("username");
	private By password= By.name("password");
	private By loginBtn=By.xpath("//button[@type='submit']");
	
	public void verifyLoginpage() throws InterruptedException {
		Thread.sleep(6000);
		driver.findElement(username).isDisplayed();
	}
	public void enterusername(String usernamrval) {
		driver.findElement(username).sendKeys(usernamrval);
	}
	
	public void enterpassword(String usernamrval) {
		driver.findElement(password).sendKeys(usernamrval);
	}
	
	public Dashboardpage clickLoginBtn() {
		driver.findElement(loginBtn).click();
		return new Dashboardpage(driver);
	}
	
}