package com.travel.testcase;

import java.io.IOException;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.travel.pageobject.LoginPage;
import com.travel.pageobject.LogoutPage;
import com.travel.utilities.DataDrivenTesting;

public class LoginTest extends BaseClass {
	
	@Test(dataProvider = "datapro")
	public void login(String user, String pass)
	{
		driver.get(url);
		LoginPage r= new LoginPage(driver);
		r.getuserName(user);
		r.getPassword(pass);
		r.clickSubmit();
	}
	
	
	
	

}
