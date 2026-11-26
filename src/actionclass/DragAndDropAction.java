package actionclass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDropAction {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriver driver=new ChromeDriver();

		

		driver.get("https://testautomationpractice.blogspot.com/");

		driver.manage().window().maximize();

		



		Actions act=new Actions(driver);

		

		

	//drag and drop1

		WebElement source=driver.findElement(By.xpath("//p[normalize-space()='Drag me to my target']"));

		WebElement target=driver.findElement(By.xpath("//div[@id='droppable']"));

				

		act.dragAndDrop(source, target).perform();

		

		//drag and drop2

	//WebElement washington=driver.findElement(By.xpath("//div[@id='box3']"));

	//WebElement us=driver.findElement(By.xpath("//div[@id='box103']"));

		

	//act.dragAndDrop(washington, us).perform();


	}

}
