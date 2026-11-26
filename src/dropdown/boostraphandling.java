package dropdown;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class boostraphandling {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));	

		driver.get("https://seleniumpractise.blogspot.com/2016/08/bootstrap-dropdown-example-for-selenium.html");

		driver.manage().window().maximize();		

		driver.findElement(By.xpath("//button[@id='menu1']")).click(); // opens dropdown options

		//text()='JavaScript'

		driver.findElement(By.xpath("//a[text()='JavaScript']")).click();

	}
	}


