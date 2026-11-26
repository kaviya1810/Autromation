package day1;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class windowcommands {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.navigate().to("https://www.amazon.in");

		//Maximize window

	//	driver.manage().window().maximize();

		//Minimize window

		//driver.manage().window().minimize();

		//Fullscreen

		//driver.manage().window().fullscreen();

		//Set window size

	driver. manage().window().setSize(new Dimension(100,100));

		//Get window size

		Dimension size = driver.manage().window().getSize();
		 System.out.println(size);
		 
		 
		// Get current window ID

		 String parent = driver.getWindowHandle();

		  System.out.println(parent);
	}

}
