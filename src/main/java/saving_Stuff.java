import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class saving_Stuff {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//1- Create a WebDriver with FirefoxDriver;
	    //2. launch the browser
	    WebDriver driver = new FirefoxDriver();
	    
	    //3. Navigate to a specific URL
	    driver.get("https://eaapp.somee.com/");
	    
	    /* driver.switchTo().newWindow(WindowType.TAB);
	    driver.get("https://www.youtube.com/");
	    
	    driver.switchTo().newWindow(WindowType.TAB);
	    driver.get("https://github.com/?locale=pt-br");
	    */
	    //4. Set it to full screen and minimize
	    	//driver.manage().window().fullscreen();
	    driver.manage().window().minimize();
	    
	    //5. getting the url
	    System.out.println("The URL of my browser: "+ driver.getCurrentUrl());
	    	
	    
	    //6. page source
	    String pageSource = driver.getPageSource();
	    if(pageSource.contains("A empresa de privacidade na Internet que te dá a possibilidade de tomar o controlo das tuas informações pessoais online")) {
	    	System.out.println("True");
	    }else {
	    		System.out.println("False");
	    }
	    
	    //System.out.println("The Source of my browser: "+ driver.getPageSource());
	    
	    //7. handle
	    for(String handle : driver.getWindowHandles()) {
		    System.out.println("handle: " + handle);
	    }
	    
	    //8. find element
	    
	    //6. Closing da browser
	     //driver.close();
	    


	}

}
