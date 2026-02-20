package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = {"@target/failedrerun.txt"},// path of failed test cases
glue =     {"stepDefination"},//path of stepdefinations
		 plugin =    { "pretty","html:target/cucumber-reports",
        		 "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
	     "rerun:target/failedrerun.txt"},
	tags="@smoke",
 monochrome = true 
)

public class Faildrunner extends AbstractTestNGCucumberTests
{

}