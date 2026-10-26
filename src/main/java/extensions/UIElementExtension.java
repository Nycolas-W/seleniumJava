package extensions;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.Select;

public class UIElementExtension {

	public static void performEnterText(WebElement locator, String value) {
		locator.click();
		locator.clear();
		locator.sendKeys(value);
	}
	//later need to make dropdownbyIndex
	public static void peformDropDownByText(WebElement locator,String dropDownText) {
	    Select select = new Select(locator);
	    select.selectByVisibleText(dropDownText);
	    }
	public static void peformDropDownByIndex(WebElement locator,int dropDownIndex) {
	    Select select = new Select(locator);
	    select.selectByIndex(dropDownIndex);
	    }

	public static void performClick(WebElement locator) {
		locator.click();	
	}
	public static void performSubmit(WebElement locator) {
		locator.submit();
	}
}
