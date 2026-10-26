package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import extensions.UIElementExtension;

public class HomePage {

	private WebDriver driver;

	public HomePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements( driver,this);
	}
	
	//Locator for login
	@FindBy(linkText = "Login")
	private WebElement lnkLogin;
	
	@FindBy(css = ".btn-link")
	private WebElement lnkLogOff;
	
	public  LoginPage clickLogin() {
		UIElementExtension.performClick(lnkLogin);
		return new LoginPage(driver);
	}
	
	//Locator for the employee list
	@FindBy(linkText = "👥 Employees")
	private WebElement lnkEmployeeList;
	 
	public  EmployeeListPage clicklnkEmployeeList() {
		UIElementExtension.performClick(lnkEmployeeList);
		return new EmployeeListPage(driver);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
	}
	
	public void clickLogOff() {
		lnkLogOff.click();
	}

}
