package seleniumTest;

import org.openqa.selenium.*;
import org.openqa.selenium.firefox.FirefoxDriver;
import pages.HomePage;

public class SeleniumTest {

	public static void main(String[] args) {

	    WebDriver driver = new FirefoxDriver();
	    
	    driver.get("https://eaapp.somee.com/");

	    HomePage homePage = new HomePage(driver);
	    var loginPage = homePage.clickLogin();

	    
	    //Page Navigation concept
	    homePage = loginPage.performLogin("admin", "password");
	    
	    
	    var EmployeeListPage = homePage.clicklnkEmployeeList();
	    
	    var CreateEmployeePage = EmployeeListPage.clicklnkCreateEmployee();
	    CreateEmployeePage.createEmployee("nu", "20", "40", "1300", "Senior", "empoyee@ompany.com");
	    
	    //LogOff(driver);
	}
	
	public static void LogOff(WebDriver driver) {
	   //log off
	    driver.findElement(By.cssSelector(".btn-link")).submit();
	}
}
