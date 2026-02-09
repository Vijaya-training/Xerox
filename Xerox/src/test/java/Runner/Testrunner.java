package Runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features = "src/test/resources/Features",
glue={"stepDefinitions","myHooks"},
tags = "@smoke and @regression",
plugin = {"pretty","html:target/cucumber-reports.html"},
monochrome = true,
dryRun = false)
public class Testrunner {
	
}
