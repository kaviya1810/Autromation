package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class hotelformtask {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.mycontactform.com/samples.php");
		driver.manage().window().maximize();
		WebElement hotel=driver.findElement(By.linkText("Hotel Reservation"));
		hotel.click();
		WebElement user=driver.findElement(By.id("user"));
		user.sendKeys("kavi");
		WebElement  password =driver.findElement(By.name("pass"));
		password.sendKeys("123456");
		WebElement login=driver.findElement(By.name("submit"));
		login.click();
WebElement fristname=driver.findElement(By.name("q2"));
fristname.sendKeys("raji");
WebElement lastname=driver.findElement(By.name("q3"));
lastname.sendKeys("kavi");
WebElement phonenumber=driver.findElement(By.xpath("//input[@name='q4']"));
phonenumber.sendKeys("6383630369");
WebElement smoking=driver.findElement(By.name("q15"));
smoking.click();
//driver.close();
}

}
