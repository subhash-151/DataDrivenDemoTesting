package com.travel.utilities;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class ReadConfiguration {

	String path="C:\\Users\\Subhash Kumar\\TechXeeria\\DataDrivenDemoProject\\confriguration\\config.properties";
	Properties pro;

	public ReadConfiguration()
	{
		FileInputStream fs=null;
		try {
			fs=new FileInputStream(path);
		} 
		catch (FileNotFoundException e) 
		{
			e.printStackTrace();
		}
		pro= new Properties();
		try {
			pro.load(fs);
		} 
		catch (IOException e) 
		{

			e.printStackTrace();
		}

	}
	public String geturl()
	{
		String ur=pro.getProperty("url");
		if (ur!=null) {
             return ur;
             }
		else {
			throw new RuntimeException("url not found");
		}
	}
	
	public String getbrowser()
	{
		String br=pro.getProperty("browser");
		if (br!=null) 
		{
           return br;
         }
		else {
			throw new RuntimeException("browser not found");
		}
	}
}
