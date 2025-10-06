package utils;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.pageClasses.AdminLogin;
import com.pageClasses.AdminLogout;

public class apputils 
{
	public static WebDriver driver;
	public static Properties conpro;
	@BeforeMethod
	public static void setup() throws Throwable
	
	{
		conpro= new Properties();
		conpro.load(new FileInputStream("./PropertyFiles/Evironment.properties"));
		if(conpro.getProperty("Browser").equalsIgnoreCase("chrome"))
        {
        	driver = new ChromeDriver();
        	driver.manage().window().maximize();
        	driver.get(conpro.getProperty("url"));
        	AdminLogin login = PageFactory.initElements(driver, AdminLogin.class);
        	login.adminLogin("admin", "master");
        }else   
        {
        	try 
        	{
        		throw new IllegalArgumentException("Browser value is not matching");
		    } catch (IllegalArgumentException e) 
        	{
				System.out.println(e.getMessage());
			}
        	
		}



	}
	@AfterMethod
	public static void teardown()
	{
		AdminLogout logout = PageFactory.initElements(driver, AdminLogout.class);
		logout.adminlogout();
		driver.quit();
	}

}
