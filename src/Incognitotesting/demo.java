 package Incognitotesting;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//ChromeOptions is a special class used to configure Chrome browser settings before starting it.
				ChromeOptions options=new ChromeOptions();
				//options.addArguments("--incognito");//adds the Incognito mode argument to Chrome.			
					options.addArguments("-incognito");
				WebDriver driver=new ChromeDriver(options); //Chrome browser using the options we set above.
					       
				driver.get("https://www.mycontactform.com/");
						
				String act_title=driver.getTitle();
				
				if(act_title.equals("Your Store"))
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

			
	
