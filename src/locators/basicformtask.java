package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class basicformtask {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.mycontactform.com/samples.php");
		WebElement Basic=driver.findElement(By.linkText("Basic Contact Form"));
		Basic.click();
		WebElement yourname=driver.findElement(By.name("q[1]"));
		 yourname.sendKeys("kaviya");
		 WebElement emailaddress=driver.findElement(By.name("email"));
		 emailaddress.sendKeys("kaviya2000@gmail.com");
		 WebElement Message=driver.findElement(By.name("q[2]"));
		 Message.sendKeys("hello");
		 WebElement submit=driver.findElement(By.xpath("//input[@name='submit']"));
		 submit.click();
		 
	}

}
