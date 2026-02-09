package myHooks;

import java.io.IOException;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;
import io.cucumber.java.Scenario;
import testBase.TestBase;

public class Hooks extends TestBase{
	
	
	
	@Before
	public void browserinitialization() throws IOException {
		LoadProperty();
		init();
		ReadExcel();
		launchApp();
		
	}
	
	
	
	@AfterStep
	public void teardown(Scenario scenario ) {
	
		byte[] screen=takeScreenShotAfterEveryStep();
		scenario.attach(screen, "image/png", "Screenshot");
	}
	
	@After
	public void close() {
		flush();
	}

}
