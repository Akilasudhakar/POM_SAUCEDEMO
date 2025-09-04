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

public class SelectProductPage {
	
	WebDriver driver;
	WebDriverWait  wait;
	ExtentTest extTest;

	public SelectProductPage(WebDriver driver, ExtentTest extTest) {
		this.driver = driver;
		wait  = new WebDriverWait(driver,Duration.ofSeconds(10));
		this.extTest = extTest;
	}
	
	public void selectProduct() {
		driver.findElement(Locators.productName).click();
		Base.sleep();
		
		try {
			
			//explicit wait for products element visibility
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("back-to-products")));
		//pass the test in Extent Report
		Reporter.generateReport(driver,extTest,Status.PASS,"Product Selected");
		
		}
		catch(TimeoutException te) {
			//fail the extent report.
			Reporter.generateReport(driver,extTest,Status.FAIL,"Product Selection is Failure");
			
		}
		
	}

}
