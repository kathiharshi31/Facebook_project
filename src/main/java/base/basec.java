package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Basec {
	
	public static String browser ="chrome";
    public static String URL="https://www.facebook.com/";
    public static WebDriver driver;
    
    public static void browserinitzation()
    {
    	switch(browser) 
    	{
    	case "chrome":
    	WebDriverManager.chromedriver().setup();
    	driver=new ChromeDriver();
    	driver.get(URL);
    	break;
    	
    	case "IE":
    	WebDriverManager.chromedriver().setup();
    	driver=new InternetExplorerDriver();
    	driver.get(URL);
    	break;
    	
    	
    	}
    }

    public static void browser_close() {
    	 driver.close();
    }
}

