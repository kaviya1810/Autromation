package alert;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class confrimationalert {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		driver.manage().window().maximize();
		
		//2). Confirmation Alert
		driver.findElement(By.xpath("//button[normalize-space()='Click for JS Confirm']")).click();
			Thread.sleep(5000);	
			Alert myalter=driver.switchTo().alert();
			myalter.accept();
			myalter.dismiss();
			}

	}


