package headlesstesting;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeOptions options=new ChromeOptions();
		options.addArguments("--headless=new");  // setting for headless mode of execution
 
 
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
 
		driver.quit();
 
 
	}

}
