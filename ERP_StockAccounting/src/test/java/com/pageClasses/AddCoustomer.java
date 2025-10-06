package com.pageClasses;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Reporter;

public class AddCoustomer 
{
	WebDriver driver;

	public AddCoustomer(WebDriver driver)
	{
		this.driver=driver;	
	}

	@FindBy(xpath= "(//a[contains(@href,'a_customerslist.php')])[2]")
	WebElement click_Customers;

	@FindBy(xpath = "(//span[contains(@data-caption,'Add')])[1]")
	WebElement click_Addicon;

	@FindBy(name = "x_Customer_Name")
	WebElement capture_Customernumber;

	@FindBy(name = "x_Supplier_Name")
	WebElement enter_Customername;

	@FindBy(name = "x_Address")
	WebElement enter_address;

	@FindBy(name = "x_City")
	WebElement enter_city;

	@FindBy(name = "x_Country")
	WebElement enter_country;

	@FindBy(name = "x_Contact_Person")
	WebElement enter_contactperson;

	@FindBy(name = "x_Phone_Number")
	WebElement enter_PhoneNumber;

	@FindBy(name = "x__Email")
	WebDriver enter_Email;

	@FindBy(name = "x_Mobile_Number")
	WebElement enter_mobileNumber;

	@FindBy(name = "x_Notes")
	WebElement enter_Notes;

	@FindBy(id = "btnAction")
	WebElement clickAddbtn;

	@FindBy(xpath = "//button[normalize-space()='OK!']")
	WebElement clickconfirmOk;

	@FindBy(xpath = "(//button[starts-with(text(),'OK')])[6]")
	WebElement click_Alertok;

	@FindBy(xpath = "//span[@data-caption='Search']")
	WebElement click_searchPanel;

	@FindBy(xpath = "//input[@id='psearch']")
	WebElement enter_searchTextbox;

	@FindBy(xpath = "//button[@id='btnsubmit']")
	WebElement click_searchButton;

	@FindBy(xpath = "//table[@class='table ewTable']/tbody/tr[1]/td[5]")
	WebElement webtable;

	public boolean validate_customer(String customername, String address, String city, String country, 
			String contactPerson, String phonenumber, String Email,String mobileNumber, String Notes) throws Throwable
	{
		Actions ac = new Actions(driver);
		WebDriverWait mywait = new WebDriverWait(driver, Duration.ofSeconds(10));
		ac.moveToElement(this.click_Customers).click().perform();
		mywait.until(ExpectedConditions.elementToBeClickable(this.click_Addicon));
		ac.moveToElement(this.click_Addicon).click().perform();
		mywait.until(ExpectedConditions.visibilityOf(this.capture_Customernumber));
		String Exp_Data = this.capture_Customernumber.getAttribute("value");
		
		this.enter_Customername.sendKeys(customername);
		this.enter_address.sendKeys(address);
		this.enter_city.sendKeys(city);
		this.enter_country.sendKeys(country);
		this.enter_contactperson.sendKeys(contactPerson);
		this.enter_PhoneNumber.sendKeys(phonenumber);
		this.enter_mobileNumber.sendKeys(mobileNumber);
		this.enter_Notes.sendKeys(Notes);
		
		this.clickAddbtn.sendKeys(Keys.ENTER);
		Thread.sleep(2000);
		
		this.clickconfirmOk.click();
		Thread.sleep(2000);
		
		this.click_Alertok.click();
		Thread.sleep(2000);
		
		if(!this.enter_searchTextbox.isDisplayed())
			this.click_searchPanel.click();
		Thread.sleep(1000);
		this.enter_searchTextbox.clear();
		this.enter_searchTextbox.sendKeys(Exp_Data);
		
		this.click_searchButton.click();
		Thread.sleep(2000);
		
		String Act_data=webtable.getText();
		if(Act_data.equals(Exp_Data))
		{
			Reporter.log("Add customer is success"+Exp_Data+"---------"+Act_data, true);
			return true;
		}
		else 
		{
			Reporter.log("Add customer is Unsuccess"+Exp_Data+"---------"+Act_data, false);
			return false;
		}


	}


}
