package Annotation;

import java.sql.Driver;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class task1 {

    WebDriver driver = new ChromeDriver();
@BeforeSuite
    void link() {

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        driver.manage().window().maximize();
    }
@BeforeClass
    void url() {

        String URL = driver.getCurrentUrl();

        System.out.println( "page url= " +URL);
        String title=driver.getTitle();
    	System.out.println("TITLE ="+title);
    }
    @Test
    void login ()
    {
     driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
    System.out.println("Username= Admin");
    
    	WebElement password =	driver.findElement(By.xpath("//input[@name='password']"));
    	password.sendKeys("admin123");
    	System.out.println("Password=admin123");	
    }
    @AfterClass
    void button ()
    {
    	driver.findElement(By.xpath("//button[@type='submit']")).click();
    }
    @BeforeMethod
    void checking()
	{
		WebElement logo = driver.findElement(By.xpath("//img[@alt='company-branding']"));
		System.out.println("logo status ="+logo.isDisplayed());
	}
    @AfterSuite
    void close() throws InterruptedException
    {
    	Thread.sleep(5000);
    	driver.quit();
    }
    
	
  
}

