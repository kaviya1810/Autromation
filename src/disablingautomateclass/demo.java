package disablingautomateclass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
ChromeOptions options=new ChromeOptions();
		
		//disables the “Chrome is being controlled by automated test software” banner that appears at the top of the browser when Selenium launches Chrome.
		
		//"excludeSwitches" is a Chrome configuration key
		//"enable-automation" is the internal switch Chrome uses to show that automation is controlling it.
		
		
		//By excluding this switch, you hide the banner and make the browser look more natural (useful for automation demos or tests that shouldn’t reveal automation).
		options.setExperimentalOption("excludeSwitches", new String[] {"enable-automation"});
 
		WebDriver driver=new ChromeDriver(options);
		     
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
 
		String act_title=driver.getTitle();
		System.out.println(act_title);
 
		//if(act_title.equals("Your Store"))
		if(act_title.equals("Free Contact and Email Forms - myContactForm.com"))
		{
		System.out.println("Test Passed");
		}
		else
		{
		System.out.println("Test Failed");
		}
 
		//driver.quit();
 
 
	}

}


	

