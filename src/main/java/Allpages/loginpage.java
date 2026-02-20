package Allpages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import base.Basec;
import generic_method.Java_method;

public class Loginpage extends Basec{


	public static By emailid= By.xpath("//input[@id='email']");
	public static By password= By.xpath("//input[@id='pass']");
	public static By loginbutton= By.xpath("//button[@name='login']");

	public static void EnterEmailID(String emailname)
	{
		driver.findElement(emailid).sendKeys(emailname);
	}
	public static void Enterpassword(String passwordname)
	{
		driver.findElement(password).sendKeys(passwordname);	
	}
	public static void Login()
	{
		driver.findElement(loginbutton).click();

	}
}



