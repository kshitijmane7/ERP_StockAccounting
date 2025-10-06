package com.pageClasses;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AdminLogout 
{
	@FindBy(xpath ="(//a[@href='logout.php'][normalize-space()='Logout'])[2]")
	WebElement objlogout;
	public void adminlogout()
	{
		objlogout.click();
	}

}
