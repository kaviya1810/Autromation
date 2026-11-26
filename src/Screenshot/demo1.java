package Screenshot;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class demo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriver driver=new ChromeDriver();//launches a new Chrome browser using Selenium WebDriver.
		
		//Selenium will wait up to 10 seconds for elements to appear before throwing a NoSuchElementException.
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.mycontactform.com/");//Opens the given URL in the Chrome browser
		driver.manage().window().maximize();//Maximizes the browser window for better visibility and consistent screenshots
		
		//1) full page screenshot
		
		//TakesScreenshot is an interface in Selenium that allows you to capture screenshots
		//we cast the driver object to TakesScreenshot, since WebDriver itself doesn’t directly have screenshot methods.
		TakesScreenshot ts=(TakesScreenshot)driver;
		
		//Captures the current visible page as an image.
		File sourcefile=ts.getScreenshotAs(OutputType.FILE);//sourcefile is object
		
		//Creates a new File object that represents the final destination path where you want to store the screenshot.
		File targetfile=new File("D:\\screenshot\\fullpage.png");//targetfile is  object
		
		//Moves (or renames) the file from its temporary location to the target location.
		
		sourcefile.renameTo(targetfile); // copy sourcefile to target file
		
 
	}

}
