package actionclass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Scrollingdemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();



		driver.get("https://testautomationpractice.blogspot.com/");		

		WebElement element =driver.findElement(By.xpath("//h2[text()='Pagination Web Table']"));

Actions act = new Actions(driver);



act.scrollToElement(element).perform();

		/*Actions act = new Actions(driver);



act.scrollByAmount(0, 1000).perform();*/

	

	}
	}


