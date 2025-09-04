package tests;

import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import pages.AddtoCartPage;
import pages.CheckoutPage;
import pages.CustomerInformationPage;
import pages.LoginPage;
import pages.LogoutPage;
import pages.OverviewPage;
import pages.SelectProductPage;

import utils.Base;
import utils.ExcelReader;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;

public class PlaceOrderTest extends Base{
	LoginPage loginPage;
	SelectProductPage selectProductPage;
	AddtoCartPage addtoCartPage;
	CheckoutPage checkoutPage;
	CustomerInformationPage customerInformationPage;
	OverviewPage overViewPage;
	LogoutPage logOutPage;
	
	 ExtentSparkReporter spark ;
	 ExtentReports extReports;
	 ExtentTest extTest;
 
	@BeforeClass
	  public void setUpReporter() {
		spark = new ExtentSparkReporter("report\\ExtentReport.html");
		extReports = new ExtentReports();
		extReports.attachReporter(spark);
	  }

	  @AfterClass
	  public void writereports() {
		  extReports.flush();
	  }

	
	 @BeforeMethod
	  public void beforeMethod()  {
		 
		 launchBrowser();
	  }

	  @AfterMethod
	  public void afterMethod() {
		  Base.sleep();
		  driver.quit();
	  }

	
	
	@Test(dataProvider = "getData")
  public void testPlaceOrder(String username, String password,String fName, String lName, String zcode) {
		extTest = extReports.createTest("Place Order Test");
		//1.Login step
		
		loginPage = new LoginPage(driver,extTest);
		loginPage.validateLogin(username, password);
		
		//2.Select Product Page step
		//extTest = extReports.createTest("Select Product Test");
		selectProductPage = new SelectProductPage(driver,extTest);
		selectProductPage.selectProduct();
		
		//3.AddtoCart Page step
		
		addtoCartPage = new AddtoCartPage(driver,extTest);
		addtoCartPage.addToCart();
		
		addtoCartPage.clickCartIcon();
		
		//4.Checkout Step
		
		checkoutPage = new CheckoutPage (driver,extTest);
		checkoutPage.clickCheckout();
		
		
		//5.Customer Information Step
		
		customerInformationPage = new CustomerInformationPage(driver,extTest);
		customerInformationPage.addCustomerDetails(fName,lName,zcode);
		
		
		//6. Overview Step
		
		overViewPage = new OverviewPage(driver,extTest);
		overViewPage.clickFinish();
		
	
		//7.Logout Step
		
		logOutPage = new LogoutPage(driver,extTest);
		logOutPage.logout();
		
		
	}
 
	@DataProvider
	  public Object[][] getData() {
	  
	   Object[][] data = ExcelReader.readData(); 
			   
	   return data;
	  }
	  
	  void sleep(int msec) {
		  try {
			Thread.sleep(msec);
		  } catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		  }
	  }
  
}
