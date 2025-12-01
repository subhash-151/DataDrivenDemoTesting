package com.travel.testcase;

import java.io.File;
import java.io.IOException;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;

import com.travel.utilities.DataDrivenTesting;
import com.travel.utilities.ReadConfiguration;

public class BaseClass {
	
	public static WebDriver driver;
	ReadConfiguration r=new ReadConfiguration();
	String url=r.geturl();
	String browser=r.getbrowser();
	
	@BeforeTest
	public void setUp()
	{
		switch (browser.toLowerCase()) {
		case "chrome":
			driver=new ChromeDriver();
			driver.manage().window().maximize();
			break;
		case "msedge":
			driver=new EdgeDriver();
			driver.manage().window().maximize();
			break;
		case "firefox":
			driver=new FirefoxDriver();
			driver.manage().window().maximize();
			break;

		default:
			driver=null;
			break;
		}
	}
	public void screenshot() throws IOException 
	{
		TakesScreenshot takesScreenshot= (TakesScreenshot)driver; 
		File scr = takesScreenshot.getScreenshotAs(OutputType.FILE); 
		File des= new File("C:\\Users\\Subhash Kumar\\TechXeeria\\DataDrivenDemoProject\\Screenshots\\sby.png" ); 
		FileUtils.copyFile(scr, des); 
	}
	@DataProvider(name="datapro")
	public String [][] getData() throws IOException
	{
		String file_name="C:\\Users\\Subhash Kumar\\OneDrive\\Desktop\\exl.xlsx";
		int row=DataDrivenTesting.getRowCount(file_name, "sheet1");
		int col=DataDrivenTesting.getColCount(file_name, "sheet1");
		
		String s1[][]= new String[row][col];
		for(int i=1;i<row;i++)
		{
			for(int j=0;j<col;j++)
			{
				s1[i-1][j]=DataDrivenTesting.getCellValue(file_name, "sheet1", i, j);
			}
		}
		return s1;
	}
	

}
