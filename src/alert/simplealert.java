package alert;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class simplealert {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		driver.manage().window().maximize();
		
		//1) Normal alert with OK button
		driver.findElement(By.xpath("//button[normalize-space()='Click for JS Alert']")).click(); // opens alert box
			Thread.sleep(5000);		
		Alert okay=driver.switchTo().alert();
		//okay =driver.switchTo().alert();
		driver.switchTo().alert().accept();
                                               
}
}
