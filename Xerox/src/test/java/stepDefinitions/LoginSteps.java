package stepDefinitions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;
import pages.Dashboardpage;
import pages.Loginpage;
import testBase.TestBase;

public class LoginSteps extends TestBase{

	Loginpage lp;
	
	
	
	@Given("User should be in the login page")
	public void ValdiateLoginpage() throws InterruptedException {
		lp=new Loginpage(driver);
		lp.verifyLoginpage();
	}

	
	@When("User enters the user ID")
	public void entersID() throws InterruptedException {
		Thread.sleep(2000);
		lp.enterusername("Admin");
	}

	
	@When("User enters the Password")
	public void enterspassword() {
		lp.enterpassword("admin123");
	  
	}

	@And("User clicks the Login button")
	public void clicksLoginbutton() {
	lp.clickLoginBtn();	
	}

	@Then("User should be navigated to the Dashboard page")
	public Dashboardpage verifyDashboardPage() {
		System.out.println("Dashboard");
		return new Dashboardpage(driver);
	}

	
}
