package main_method;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WindowType;

import Allpages.Loginpage;

public class Tco1 extends Loginpage {

	public static  void main(String[] args) throws IOException {
		
		String emailid="";
		String password="";
		String path="C:\\excel sheet";

		FileInputStream fs=new FileInputStream(path);
		XSSFWorkbook workbook=new XSSFWorkbook(fs);
		XSSFSheet sheet=workbook.getSheet("excelsheet1");
		
		int rows =sheet.getLastRowNum();//count of rows
		
		for (int i=1;i<=rows;i++)
		{
			emailid=sheet.getRow(i).getCell(0).getStringCellValue();
			password=sheet.getRow(i).getCell(1).getStringCellValue();
		}
		
		
		browserinitzation();
		EnterEmailID("harshi@33");
		Enterpassword("p233@#");
		Login();
		browser_close();		
		
		
//		driver.switchTo().newWindow(WindowType.TAB).get("https://www.google.com/");
//		driver.switchTo().newWindow(WindowType.TAB).get("https://www.facebook.com/");
		
	}

}
