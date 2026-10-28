package seleniumTest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;

public class NGTest2 {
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
	
	@Parameters({"UserName", "Password"})
	@Test(priority = 1)
	public void testBEmployee(String userName, String password) {
		 	homePage = loginPage.performLogin(userName, password);
		    var EmployeeListPage = homePage.clicklnkEmployeeList();
		    
		    var CreateEmployeePage = EmployeeListPage.clicklnkCreateEmployee();
		    CreateEmployeePage.createEmployee("aaaaaaaaaaaaa", "20", "40", "1300", "Senior", "empoyees@d.com");
	}
	
	@Test(dataProvider = "CreateEmployee")
	public void testWithDataProvider(String name,String age, String durationWorked, String salary, String role, String email) {
		 	homePage = loginPage.performLogin("admin", "password");
		    var EmployeeListPage = homePage.clicklnkEmployeeList();
		    
		    var CreateEmployeePage = EmployeeListPage.clicklnkCreateEmployee();
		    CreateEmployeePage.createEmployee(name, age, durationWorked, salary, role, email);
	}
	
	
	@DataProvider(name = "CreateEmployee")
	public static Object[][] createEmployeeData(){
		return new Object[][] {
			new Object[] {
					"aaaaaaaaaaaaa", "20", "40", "1300", "Senior", "empoyees@d.com"
			}
		};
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