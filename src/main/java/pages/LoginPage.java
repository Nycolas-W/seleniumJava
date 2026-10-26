package pages;
//import org.openqa.selenium.*;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
//import org.openqa.selenium.support.PageFactory;
import extensions.UIElementExtension;

public class LoginPage {

	private WebDriver driver;

	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements( driver,this);

	}
	@FindBy(name = "UserName")
	private WebElement txtUserName ;
	
	@FindBy(name = "Password")
	private WebElement txtPassword;
	
	@FindBy(css = ".btn")
	private WebElement btnLogin;
	
	public HomePage performLogin(String userName, String password) {
	    UIElementExtension.performEnterText(txtUserName,userName);
	    UIElementExtension.performEnterText(txtPassword,password);
	    UIElementExtension.performClick(btnLogin);
	    return new HomePage(driver);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
