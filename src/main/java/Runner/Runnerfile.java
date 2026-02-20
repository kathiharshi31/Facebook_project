package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions

(
		features = {"harshi/Login.feature"},
		
		glue =     {"stepDefination"},
		
				plugin =    { "pretty","html:target/cucumber-reports",
	     "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"},				 
		
		tags="@Smoke",
				 
				 monochrome = true 
)


public class RunnerFile extends AbstractTestNGCucumberTests{
	
}
		