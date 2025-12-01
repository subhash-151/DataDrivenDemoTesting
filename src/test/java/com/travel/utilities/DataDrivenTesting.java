package com.travel.utilities;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class DataDrivenTesting {
	
	public static XSSFWorkbook wb;
	public static XSSFSheet ws;
	public static XSSFRow rw;
	public static XSSFCell cl;
	public static FileInputStream fn;
	
	public static int getRowCount(String file_name, String sheet) throws IOException
	{
		fn= new FileInputStream(file_name);
		wb=new XSSFWorkbook(fn);
		  ws= wb.getSheet(sheet);
		  int totalRow = ws.getLastRowNum()+1;
		  
		return totalRow;
		
	}
	public static int getColCount(String file_name, String sheet) throws IOException
	{
		fn= new FileInputStream(file_name);
		wb=new XSSFWorkbook(fn);
		  ws= wb.getSheet(sheet);
		  int totalCol = ws.getRow(0).getLastCellNum();
		return totalCol;
		
	}
	public static String getCellValue(String file_name, String sheet,int r,int c) throws IOException
	{
		fn= new FileInputStream(file_name);
		wb=new XSSFWorkbook(fn);
		  ws= wb.getSheet(sheet);
		  cl=ws.getRow(r).getCell(c);
		return cl.getStringCellValue();
		
	}
	

}
