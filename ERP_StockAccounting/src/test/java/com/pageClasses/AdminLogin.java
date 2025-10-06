package com.pageClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Reporter;

public class AdminLogin
{
	WebDriver driver;
	@FindBy(name = "username")
	WebElement objuser;
	@FindBy(xpath = "//input[@id='password']")
	WebElement objpass;
	@FindBy(id = "btnsubmit")
	WebElement objloginbtn;
	
	public void adminLogin(String user, String pass)
	{
		objuser.clear();
		objuser.sendKeys(user);
		objpass.clear();
		objpass.sendKeys(pass);
		objloginbtn.click();
		
		String Expected = "dashboard";
		String Actual = driver.getCurrentUrl();
		if(Actual.contains(Expected))
		{
			Reporter.log("Login success", true );
		}else
		{
			Reporter.log("Login Unsuccess",true);
		}
	}

}
