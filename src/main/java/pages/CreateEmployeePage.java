package pages;

//import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import extensions.UIElementExtension;
public class CreateEmployeePage {
	
	//Create new
	private WebDriver driver;

	public CreateEmployeePage(WebDriver driver) {
		this.driver = driver;
		//using findby needs a pagefactory
		PageFactory.initElements( driver,this);
	}
	
	@FindBy(name = "Name")
	private WebElement txtName;
	
	@FindBy(name = "Age")
	private WebElement txtAge;
	
	@FindBy(name = "DurationWorked")	
	private WebElement txtDurationWorked;
	
	@FindBy(name = "Salary")
	private WebElement txtSalary; 
	
	@FindBy(name = "Grade")
	private WebElement txtGrade; 	
	
	@FindBy(name = "Email")
	private WebElement txtEmail; 
	
	@FindBy(css = ".btn-submit")
	private WebElement submitEmployee; 
	
	

	public EmployeeListPage createEmployee(String name,String age,String durationWorked,String salary,String grade,String email) {
		 	UIElementExtension.performEnterText( txtName, name);
		    UIElementExtension.performEnterText(txtAge, age);
		    UIElementExtension.performEnterText( txtDurationWorked, durationWorked);
		    UIElementExtension.performEnterText( txtSalary, salary);
		    //had to use select for drop down, tex and index are different
		    UIElementExtension.peformDropDownByText( txtGrade, grade);
		    UIElementExtension.performEnterText(txtEmail, email);
		    UIElementExtension.performSubmit( submitEmployee);

		return new EmployeeListPage(driver);
	}
	//grid with all the list of employee
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
