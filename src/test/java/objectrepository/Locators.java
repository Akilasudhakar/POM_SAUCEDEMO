package objectrepository;

import org.openqa.selenium.By;

public class Locators {
	
	//before are the login page locators
	
	public static By userName = By.id("user-name");
	public static By password = By.id("password");
	public static By loginButton = By.id("login-button");

	//beleow are the product page locators
	
	public static By productName = By.xpath("//*[@id=\"item_4_title_link\"]/div");
	
	//below are the addtocart page locators
	
	public static By addtocartbtn = By.id("add-to-cart");
	public static By clickcarticon = By.xpath("//*[@id=\"shopping_cart_container\"]/a");
	
	//below are the checkout page locators
	
	public static By checkoutbtn = By.id("checkout");
	
	//below are the customerInfo Page locators
	
	public static By firstName = By.id("first-name");
	public static By lastName = By.id("last-name");
	public static By zipcode = By.id("postal-code");
	public static By continuebtn = By.id("continue");
	
	//below are the overview page locators
	
	public static By finishbtn = By.id("finish");
	
	//below are the logout page locators
	
	public static By clickslide = By.id("react-burger-menu-btn");
	public static By clicklogout = By.id("logout_sidebar_link");
	
}
