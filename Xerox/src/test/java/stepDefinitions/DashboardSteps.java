package stepDefinitions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import pages.Dashboardpage;
import testBase.TestBase;

public class DashboardSteps extends TestBase{
	
	Dashboardpage dp = new Dashboardpage(driver);
	@Then("User see the user name in the Dashboard page")
	public void Dashboardverification() throws InterruptedException {
			Thread.sleep(5000);
			driver.findElement(By.xpath("//p[@class='oxd-userdropdown-name']")).isDisplayed();
	}
	
	@Then("User see the Admin Option")
	public void verifyadminlin() {
		dp.veriyAdmin();
	}

}
