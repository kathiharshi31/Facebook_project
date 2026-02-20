package stepDefination;

import java.io.IOException;

import com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter;

import Allpages.Loginpage;
import generic_method.Java_method;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class LoginStepDefination extends Loginpage {

    @Given("user is on login page")
    public void user_is_on_login_page() throws IOException {
        browserinitzation();
        ExtentCucumberAdapter.addTestStepLog("application is launched successfully");
    	ExtentCucumberAdapter.addTestStepScreenCaptureFromPath(Java_method.capturescreenshot());
    }

    @When("user enters valid username {string}")
    public void user_enters_valid_username(String emailid) throws IOException {
        EnterEmailID(emailid);
        ExtentCucumberAdapter.addTestStepLog("user entered email successfully");
        ExtentCucumberAdapter.addTestStepScreenCaptureFromPath(Java_method.capturescreenshot());
    }
    @When("^user enters valid usernameM \"([^\"]*)\"$")
    public static void userentersvalidusername(String emailid) throws IOException
    {
    	EnterEmailID(emailid);
    	ExtentCucumberAdapter.addTestStepLog("user entered the email id successfully  "+ emailid);
    	ExtentCucumberAdapter.addTestStepScreenCaptureFromPath(Java_method.capturescreenshot());
    }
    @And("^user enters valid passwordM \"([^\"]*)\"$")
    public static void userentersvalidpassword(String password) throws IOException
    {
    	 Enterpassword(password);
    	 ExtentCucumberAdapter.addTestStepLog("user entered the password  successfully  "+ password);
    		ExtentCucumberAdapter.addTestStepScreenCaptureFromPath(Java_method.capturescreenshot());
    }

    @And("user enters valid password {string}")
    public void user_enters_valid_password(String password) throws IOException {
        Enterpassword(password);
        ExtentCucumberAdapter.addTestStepLog("user entered password successfully");
        ExtentCucumberAdapter.addTestStepScreenCaptureFromPath(Java_method.capturescreenshot());
    }

    @And("clicks on submit")
    public void clicks_on_submit() throws IOException {
        Login();
        ExtentCucumberAdapter.addTestStepLog("login button is clicked successfully");
    	ExtentCucumberAdapter.addTestStepScreenCaptureFromPath(Java_method.capturescreenshot());
    }
}
