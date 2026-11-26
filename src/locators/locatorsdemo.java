package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class locatorsdemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.mycontactform.com/samples.php");
		// tagname =input
		//att name 1 =name
		//att value 1=subject;
         // att name 2 = id
		//attvalue  2 =subject
		//WebElement subject=driver.findElement(By.name("subject"));
		//subject.sendKeys("testing");
		WebElement emailaddress =driver.findElement(By.id("email"));
		emailaddress.sendKeys("kaviyagmail.com");		
	//	WebElement basicform=driver.findElement(By.linkText("Basic Contact Form"));
			//	basicform.click();
				//partial linktext
				//WebElement detailedform=driver.findElement(By.partialLinkText("Detailed"));
				//detailedform.click();
		
		//XPath
		WebElement subject=driver.findElement(By.xpath("//input[@name='subject']"));
		subject.sendKeys("testing");
		WebElement market=driver.findElement(By.xpath("//input[@value='0']"));
		market.click();
	
	}

}
