package dateselector;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.mycontactform.com/samples.php");
		driver.manage().window().maximize();
		WebElement dateselect=driver.findElement(By.xpath("//input[@name='q7']"));
		//dateselect.sendKeys("22-12-2023");
//Sample Email Forms - myContactForm.com
//Sample e-mail and contact forms.  Types of forms include feedback forms, web forms, questionnaires, surveys, polls, registration forms, and other types of web forms.
		dateselect.click();
		WebElement month=driver.findElement(By.xpath("//select[@class='ui-datepicker-month']"));
		Select obj=new Select(month);
		obj.selectByIndex(3);
		WebElement year=driver.findElement(By.xpath("//select[@class='ui-datepicker-year']"));
		Select obj1=new Select(year);
		obj1.selectByVisibleText("2010");
	String expectedValue="21";
	List<WebElement> dates = driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//a"));
 //enhancedforloop
	       /* for (WebElement d : dates) {
	            String actualValue = d.getText();
	            if (actualValue.equals(expectedValue)) {
	                d.click();
	                break;*/
	            
	        
		//normal for loop 
	        
	       
	        	     
	         
	        for (int i = 0; i < dates.size(); i++) {
	            String actualValue = dates.get(i).getText();
	         
	            if (actualValue.equals(expectedValue)) {
	                dates.get(i).click();
	                break;
	            }
	        }
	         
	}

}
