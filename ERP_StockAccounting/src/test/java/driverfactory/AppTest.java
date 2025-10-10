 
package driverfactory;





import org.openqa.selenium.support.PageFactory;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.pageClasses.AddSupplier;
import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

import utils.ExcelFileUtil;
import utils.apputils;

public class AppTest extends  apputils
{
	String fileInputpath= "./DataTable/ERPdata.xlsx";
	String supplierResults="./DataTable/Supplier.xlsx";
	String customerResults="./DataTable/customer.xlsx";
	
	ExtentReports reports;
	ExtentTest logger;
	ExcelFileUtil xl ;
	@Test(priority = 0,enabled = false)				
	public void verify_sipplier() throws Throwable
	{
	  reports = new ExtentReports("./target/ExtentReports/Erp.html");
		xl = new ExcelFileUtil(fileInputpath);
		int rc = xl.rowCount("supplierdata");
		Reporter.log("No of rows in supplier sheet"+rc, true);
		for(int i=1;i<rc;i++)
		{
			logger = reports.startTest("Verify Supplier");
			logger=reports.startTest("Validate login");
			logger.assignAuthor("kshitij");
			
			String sname = xl.getCelldata("supplierdata", i, 0);
		    String address = xl.getCelldata("supplierdata", i, 1);
		    String city = xl.getCelldata("supplierdata", i, 2);
		    String country = xl.getCelldata("supplierdata", i, 3);
		    String cperson = xl.getCelldata("supplierdata", i, 4);
		    String pnumber = xl.getCelldata("supplierdata", i, 5);
		    String email = xl.getCelldata("supplierdata", i, 6);
		    String mnumber = xl.getCelldata("supplierdata", i, 7);
		    String notes = xl.getCelldata("supplierdata", i, 8);
		    
		    AddSupplier sup = PageFactory.initElements(driver, AddSupplier.class);
		    boolean res = sup.validate_supplier(sname, address, city, country, cperson, pnumber, email, mnumber, notes);
		    logger.log(LogStatus.INFO,sname+"   "+address+"   "+city+"   "+country+"   "+cperson+"   "+pnumber+"   "+email+"   "+mnumber+"   "+notes);
		    if(res)
		    {
		    	logger.log(LogStatus.PASS,"Add supplier success");
		    	xl.setCelldata("SupplierData", i, 9, "Pass", supplierResults);
		    }
		    else
		    {
		    	logger.log(LogStatus.FAIL, "Add Supplier Unsuccess");
		    	xl.setCelldata("SupplierData", i, 9, "Pass", supplierResults);	
		    }
		    reports.endTest(logger);
		    reports.flush();
		}
		
		
	}
	
	
	@Test(priority = 1,enabled = true)
	public void verify_customer() throws Throwable
	{
	  reports = new ExtentReports("./target/ExtentReports/customer.html");
		xl = new ExcelFileUtil(fileInputpath);
		int rc = xl.rowCount("customerData");
		Reporter.log("No of rows in customer sheet"+rc, true);
		for(int i=1;i<rc;i++)
		{
			logger = reports.startTest("Verify Supplier");
			logger=reports.startTest("Validate login");
			logger.assignAuthor("kshitij");
			
			String cname = xl.getCelldata("customerData", i, 0);
		    String address = xl.getCelldata("customerData", i, 1);
		    String city = xl.getCelldata("customerData", i, 2);
		    String country = xl.getCelldata("customerData", i, 3);
		    String cperson = xl.getCelldata("customerData", i, 4);
		    String pnumber = xl.getCelldata("customerData", i, 5);
		    String email = xl.getCelldata("customerData", i, 6);
		    String mnumber = xl.getCelldata("customerData", i, 7);
		    String notes = xl.getCelldata("customerData", i, 8);
		    
		    AddSupplier sup = PageFactory.initElements(driver, AddSupplier.class);
		    boolean res = sup.validate_supplier(cname, address, city, country, cperson, pnumber, email, mnumber, notes);
		    logger.log(LogStatus.INFO,cname+"   "+address+"   "+city+"   "+country+"   "+cperson+"   "+pnumber+"   "+email+"   "+mnumber+"   "+notes);
		    if(res)
		    {
		    	logger.log(LogStatus.PASS,"Add customer success");
		    	xl.setCelldata("SupplierData", i, 9, "Pass", customerResults);
		    }
		    else
		    {
		    	logger.log(LogStatus.FAIL, "Add customer Unsuccess");
		    	xl.setCelldata("customerData", i, 9, "Pass", customerResults);	
		    }
		    reports.endTest(logger);
		    reports.flush();
		}
		
		
	}
	

}
