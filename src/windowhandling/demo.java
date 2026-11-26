package windowhandling;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class demo {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
//https://www.demo.guru99.com/popup.php
		WebDriver driver = new ChromeDriver();
		String url="https://www.demo.guru99.com/popup.php";
			driver.get(url);
				driver.manage().window().maximize();
		Thread.sleep(3000);
		String MainWindow=driver.getWindowHandle();
		System.out.println(MainWindow);
		WebElement clickhere=driver.findElement(By.xpath("//a[contains(text(),'Click Here')]"));
		clickhere.click();
		Thread.sleep(5000);
				Set<String>s1=driver.getWindowHandles();
		Iterator<String>i1=s1.iterator();//
			while(i1.hasNext())//has  will check  have next  value anb next will select  value  
				{
			String ChildWindow=i1.next();
		if(!MainWindow.equalsIgnoreCase(ChildWindow))
		{
		driver.switchTo().window(ChildWindow);
		 
		WebElement email=driver.findElement(By.xpath("//input[@name='emailid']"));
				email.sendKeys("stsrjgkgglll");
		 
				Thread.sleep(2000);
				driver.close();
		 
				}
				}
				driver.switchTo().window(MainWindow);
	
		}
		
				}

		 
	
		


