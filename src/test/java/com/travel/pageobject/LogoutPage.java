package com.travel.pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LogoutPage {
	
public WebDriver lDriver;
	
	public LogoutPage(WebDriver rDriver)
	{
		lDriver=rDriver;
		
		PageFactory.initElements(rDriver, this);
	}
	
	@FindBy(xpath = "//a[text()='Log out']") WebElement logout;
	

	  public void clickLogout()
	  {
		  logout.click();
	  }
	 
}
