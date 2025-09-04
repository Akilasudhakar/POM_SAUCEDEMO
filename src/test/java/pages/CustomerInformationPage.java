package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import objectrepository.Locators;
import utils.Base;
import utils.Reporter;

public class CustomerInformationPage {
	
	WebDriver driver;
	WebDriverWait  wait;
	ExtentTest extTest;

	public CustomerInformationPage(WebDriver driver, ExtentTest extTest) {
		this.driver = driver;
		wait  = new WebDriverWait(driver,Duration.ofSeconds(10));
		this.extTest = extTest;
	}
	
	public void addCustomerDetails(String fName,String lName,String zcode) {
		
		
		driver.findElement(Locators.firstName).sendKeys(fName);
		Base.sleep();
		driver.findElement(Locators.lastName).sendKeys(lName);
		Base.sleep();
		driver.findElement(Locators.zipcode).sendKeys(zcode);
		Base.sleep();
		driver.findElement(Locators.continuebtn).click();
		Base.sleep();
		
		try {
			
			//explicit wait for products element visibility
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("finish")));
				//By.xpath("//*[@id=\"header_container\"]/div[2]/span")));
		//pass the test in Extent Report
		Reporter.generateReport(driver,extTest,Status.PASS,"Entered Customer Details are Success ");
		
		}
		catch(TimeoutException te) {
			//fail the extent report.
			Reporter.generateReport(driver,extTest,Status.FAIL,"Entered Customer Details are Failure");
			
		}
		
	}

}
