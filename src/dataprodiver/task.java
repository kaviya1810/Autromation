package dataprodiver;

import static org.testng.Assert.assertEquals;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class task {
	WebDriver driver = new ChromeDriver();
	 @DataProvider (name="hello")
	 Object[][] details()
	 {
	 
		 Object data [][]=
	 {
			 {"kaviya@123gmail.com","Kaviya@1810"},
			 {"kavi@gmail.com","123456"},
			 
	 };
				 
	 
	 return data;
	

}

@BeforeSuite
void links()
{
	driver.get("https://demowebshop.tricentis.com/login?utm_source=chatgpt.com");
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
}
@Test(dataProvider="hello")
void login(String email, String password) throws InterruptedException
{
	driver.findElement(By.xpath("//input[@class='email']")).sendKeys(email);
	driver.findElement(By.xpath("//input[@class='password']")).sendKeys(password);
	driver.findElement(By.xpath("//input[@value='Log in']")).click();
	//Thread.sleep(5000);
	boolean logout=driver.findElement(By.xpath("//a[normalize-space()='Log out']")).isEnabled();	
	driver.findElement(By.xpath("//a[normalize-space()='Log out']")).click();
	driver.findElement(By.xpath("//a[normalize-space()='Log in']")).click();
	if(logout==true)
	{
		Assert.assertTrue(true);		
	}
	else
	{
		Assert.assertTrue(false);
	}
	
}
}