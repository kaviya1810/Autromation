package Screenshot;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class specificscreenshot {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
				driver.get("https://www.mycontactform.com/samples.php");
		driver.manage().window().maximize();
	//	WebElement sample=driver.findElement(By.linkText("Sample Forms"));
	//sample.click();
		//3) capture the screenshot of webelement
				WebElement submit=driver.findElement(By.xpath("(//input[@name='submit'])"));
				//TakesScreenshot ts=(TakesScreenshot)driver;//full page 
				File sourcefile=submit.getScreenshotAs(OutputType.FILE);	//particular element			
				File targetfile=new File("D:\\screenshot\\submit.jpg");
				sourcefile.renameTo(targetfile); // copy sourcefile to target file
				
 
	}

}
