package actionclass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class slidedemo {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		 WebDriver driver = new ChromeDriver();



	        driver.get("https://testautomationpractice.blogspot.com/");

	        driver.manage().window().maximize();



	        // Slider handle

	        WebElement slider =driver.findElement(By.xpath("//span[contains(@class,'ui-slider-handle')]"));



	        Actions act = new Actions(driver);



	        // Move slider 80 pixels to the right

	      act.dragAndDropBy(slider, 80, 0).perform();



	    Thread.sleep(2000);



	        // Move slider 40 pixels to the left

	        act.dragAndDropBy(slider, -40, 0).perform();



	        //driver.quit();

	    }
	}


