package uploadfile;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
 
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		//single  file   upload
 //input[@id='singleFileInput']
		WebElement choose=driver.findElement(By.xpath("//input[@id='singleFileInput']"));
		//choose.sendKeys("C:\\Users\\Kaviya\\Desktop\\DSC00283.JPG");
		//or
		String  file1 = "C:\\Users\\Kaviya\\Desktop\\DSC00283.JPG";
		choose.sendKeys(file1);
		
		// multiple  file  upload 
		
	WebElement mulitple =driver.findElement(By.xpath("//input[@id='multipleFilesInput']"));
		String file3 ="C:\\Users\\Kaviya\\Downloads\\image (2).png";
		String file4 = "C:\\Users\\Kaviya\\Downloads\\image (1).png";
		mulitple.sendKeys(file3  +"\n"+ file4);		
		}

}
