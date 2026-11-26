package actionclass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseHoverAction {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriver driver=new ChromeDriver();

		

		driver.get("https://www.mycontactform.com/index.php");

		driver.manage().window().maximize();

		

		WebElement sampleforms=driver.findElement(By.xpath("//a[text()='Sample Forms']"));

		

		Actions act=new Actions(driver);//create object as  act 

		//Mouse hover

		act.moveToElement(sampleforms).click().perform();
WebElement subject =driver.findElement(By.xpath("//input[@name='subject']"));
Actions sub= new Actions(driver);
sub.moveToElement(subject).click().perform();                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       

	}
	}


