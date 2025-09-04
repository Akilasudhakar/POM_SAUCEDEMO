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


public class AddtoCartPage {
	WebDriver driver;
	WebDriverWait  wait;
	ExtentTest extTest;

	public AddtoCartPage(WebDriver driver, ExtentTest extTest) {
		this.driver = driver;
		wait  = new WebDriverWait(driver,Duration.ofSeconds(10));
		this.extTest = extTest;
	}

	public void addToCart() {
		
		driver.findElement(Locators.addtocartbtn).click();
		Base.sleep();
		
		try {
			
			//explicit wait for products element visibility
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("remove")));
		//pass the test in Extent Report
		Reporter.generateReport(driver,extTest,Status.PASS,"Add to Cart success");
		
		}
		catch(TimeoutException te) {
			//fail the extent report.
			Reporter.generateReport(driver,extTest,Status.FAIL,"Add to Cart is Failure");
			
		}
		
	}
	public void clickCartIcon() {
		driver.findElement(Locators.clickcarticon).click();
		Base.sleep();
try {
			
			//explicit wait for products element visibility
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("title")));
		//pass the test in Extent Report
		Reporter.generateReport(driver,extTest,Status.PASS,"Checkout page is success");
		
		}
		catch(TimeoutException te) {
			//fail the extent report.
			Reporter.generateReport(driver,extTest,Status.FAIL,"Checkout page is Failure");
			
		}
		
	}

}
