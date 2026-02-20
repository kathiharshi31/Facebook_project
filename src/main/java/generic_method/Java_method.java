package generic_method;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;

import base.Basec;

public class Java_method extends Basec {
	
	public static void javascriptExecutor_click(WebElement ele)
	{
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", ele);
	}

	public static String capturescreenshot() throws IOException
	{
		TakesScreenshot tc = (TakesScreenshot) driver;

		File scrfile = tc.getScreenshotAs(OutputType.FILE);
		File destfile = new File("C:\\ScreenShort\\ScreenCapture_" 
                + System.currentTimeMillis() + ".png");
		                         

		FileUtils.copyFile(scrfile, destfile);

		return destfile.getAbsolutePath();
	}
}
