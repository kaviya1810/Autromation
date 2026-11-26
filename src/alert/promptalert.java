package alert;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class promptalert {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		driver.manage().window().maximize();	
		//3)Prompt Alert
		driver.findElement(By.xpath("//button[@onclick='jsPrompt()']")).click();
		Alert jsalter =driver.switchTo().alert();
		jsalter.sendKeys("hi");
		Thread.sleep(5000);	
		jsalter.accept();	
	}
}
