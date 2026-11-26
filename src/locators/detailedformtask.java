package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class detailedformtask {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.mycontactform.com/samples.php");
		WebElement Basic=driver.findElement(By.partialLinkText("Detailed Contact"));
		Basic.click();
		WebElement Subject=driver.findElement(By.xpath("//input[@name='subject']"));
		Subject.sendKeys("MRS");
		WebElement Name=driver.findElement(By.xpath("//input[@name='q[1]']"));
		Name.sendKeys("raji");
		WebElement emailaddress=driver.findElement(By.name("email"));
		emailaddress.sendKeys("kaviyagmail.com");
	 WebElement mailaddress= driver.findElement(By.name("q[2]"));
	 mailaddress.sendKeys("303 Dayrell Dr.");
	 WebElement city= driver.findElement(By.name("q[3]"));
	 city.sendKeys("Hubert");
	 WebElement Zipcode= driver.findElement(By.xpath("//input[@name='q[5]']"));
	 Zipcode.sendKeys("28539");
	 	}

}
