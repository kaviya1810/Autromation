 package porpertyfile;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class demo {

	public static void main(String[] args) throws IOException{
		// TODO Auto-generated method stub
		
		 // Step 1: Create Properties object
       Properties prop = new Properties();

       // Step 2: Load the property file
       FileInputStream fis = new FileInputStream("C:\\Users\\Kaviya\\eclipse-workspace\\automation\\src\\porpertyfile\\config.properties");
       prop.load(fis);

       // Step 3: Read the URL from the file
       String url = prop.getProperty("URL");
		WebDriver driver=new ChromeDriver();
		driver.get(url);
		   System.out.println("Page title: " + driver.getTitle());

	}

}
