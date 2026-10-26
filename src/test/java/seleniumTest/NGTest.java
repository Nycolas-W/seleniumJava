package seleniumTest;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;
import org.openqa.selenium.firefox.FirefoxDriver;

public class NGTest {
	private WebDriver driver;
	private HomePage homePage;
	private LoginPage loginPage;
	
	@BeforeTest
	public void RunBeforeTest() {
		driver = new FirefoxDriver();
    
		driver.get("https://eaapp.somee.com/");
		 homePage = new HomePage(driver);
		 //login page used to be its own test
	     loginPage = homePage.clickLogin();
	}
	
	@Test(priority = 1)
	public void testBEmployee() {
		 	homePage = loginPage.performLogin("admin", "password");
		    var EmployeeListPage = homePage.clicklnkEmployeeList();
		    
		    
		    var CreateEmployeePage = EmployeeListPage.clicklnkCreateEmployee();
		    CreateEmployeePage.createEmployee("aaaaaaaaaaaaa", "20", "40", "1300", "Senior", "empoyees@d.com");
	}
	
	@AfterTest
	public void AfterTextExecution() {
		//logoff used to be its own test
		homePage.clickLogOff();
		if (driver != null) {
		System.out.println("closing it");
		driver.quit();
		}
	}}