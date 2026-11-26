package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class cssselector {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		// CSS SELECTORS - NAME FIELD 
		// 1. Tag + ID      tag#id
 
		//driver.findElement(By.cssSelector("input#name")).sendKeys("Sree Balaji");
 //	driver.findElement(By.cssSelector("#name")).sendKeys("Sree Balaji");
 
 
		// 2. Tag + Class      tag.classname
 
		//driver.findElement(By.cssSelector("input.form-control")).sendKeys("Sree Balaji");
 
		//driver.findElement(By.cssSelector(".form-control")).sendKeys("Sree Balaji");
 
 
		// 3. Tag + Attribute      tag[attribute='value']
 
		driver.findElement(By.cssSelector("input[placeholder='Enter Name']")).sendKeys("Sree Balaji");
 
		//driver.findElement(By.cssSelector("[placeholder='Enter Name']")).sendKeys("Sree Balaji");
 
 
		// 4. Tag + Class + Attribute
 
		//driver.findElement(By.cssSelector("input.form-control[id='name']")).sendKeys("Sree Balaji");
 
		//driver.findElement(By.cssSelector(".form-control[id='name']")).sendKeys("Sree Balaji");
	}
 
	}


