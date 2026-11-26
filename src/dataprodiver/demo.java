package dataprodiver;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class demo {
WebDriver driver;
	
	@BeforeClass
	void setup()
	{
		driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	
	@Test(dataProvider="dp")//Enters email and password from the DataProvider.
	void testLogin(String email, String pwd) throws InterruptedException//two parameters → email and pwd
	{
		driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys(email);
		driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys(pwd);
		driver.findElement(By.xpath("//input[@value='Login']")).click();
		Thread.sleep(2000);
		
		//Checks if "My Account" heading is visible after login.
		//If login is successful → it logs out and marks test as pass.
		//If login fails → it fails the test explicitly using Assert.fail().
 
		boolean status=driver.findElement(By.xpath("//h2[normalize-space()='My Account']")).isDisplayed();
		if(status==true)
		{
		driver.findElement(By.xpath("//a[@class='list-group-item'][normalize-space()='Logout']")).click();
		Assert.assertTrue(true);
		}
		else
		{
			Assert.fail();
		}
		
	}
	
	
	@AfterClass
	void tearDown()//Closes the browser once after all tests are done.
	{
		driver.close();
	}
	
	//@DataProvider(name="dp") — creates a DataProvider named dp.
	//It returns a 2D Object array (Object[][]) — each row is one set of test data.
	//Each row → represents one test iteration.
	//Each column → represents one test parameter (email, password).
	//@DataProvider(name="dp", indices= {0,3,4})//Only use rows 0, 3, and 4 → i.e., only these 3 sets of data will run.
	                                //This is useful when you want to skip some test data temporarily.name need  to give 
	
	@DataProvider(name="dp")  
	
	Object[][] loginData()              //indices= {0,3,4}--> this  not need if  we given  0,3,4index will check
	{
		
		Object data[][]= {   
							{"kaviya@123gmail.com", "123456"},
							{"xyz@gmail.com", "test012"},
							{"john@gmail.com", "test@123"},
							{"pavi123@gmail.com", "test@123"},
							{"johncanedy@gmail.com", "test"},
				
						};
		
		return data;
		
	}




}
