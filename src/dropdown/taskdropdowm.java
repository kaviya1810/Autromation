package dropdown;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class taskdropdowm {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriver driver =new ChromeDriver ();
driver.get("https://www.mycontactform.com/samples.php");
driver.manage().window().maximize();
WebElement drop =driver.findElement(By.xpath("//select[@name='q3']"));
drop.click();
WebElement select=driver.findElement(By.xpath("//option[@value='First Option']"));
select.click();
Thread.sleep(1000);
WebElement State1 =driver.findElement(By.xpath("//select[@name='q8']"));
Select state=new  Select(State1);
state.selectByIndex(2);
WebElement country1=driver.findElement(By.xpath("//select[@name='q9']"));
Select country= new Select(country1);
country.selectByValue("American Samoa");
WebElement Provions1= driver.findElement(By.xpath("//select[@name='q10']"));
Select provions = new Select(Provions1);
provions.selectByVisibleText("Yukon");
WebElement name1=driver.findElement(By.xpath("//select[@name='q11_title']"));
Select name = new Select(name1);
name.selectByIndex(1);
driver.findElement(By.xpath("//input[@placeholder='First Name']")).sendKeys("kaviya");
driver.findElement(By.xpath("//input[@placeholder='Last Name']")).sendKeys(".P");
 List<WebElement>count=country.getOptions();
 System.out.println(count.size());
	}
}
