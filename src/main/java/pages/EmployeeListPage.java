package pages;

//import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import extensions.UIElementExtension;

import org.openqa.selenium.WebElement;

public class EmployeeListPage {
	
	private WebDriver driver;
	public EmployeeListPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements( driver,this);
	}
	
	//Locator for the employee list
		@FindBy(linkText = "+ New Employee")
		private WebElement lnkCreateEmployee;
		 
		public  CreateEmployeePage clicklnkCreateEmployee() {
			UIElementExtension.performClick(lnkCreateEmployee);
			return new CreateEmployeePage(driver);
		}
		

	public static void main(String[] args) {

	}

}
