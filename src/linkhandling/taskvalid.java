package linkhandling;

import java.net.HttpURLConnection;
import java.net.URL;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class taskvalid {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver= new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com");
		driver.manage().window().maximize();
		try
		{
			WebElement apple =driver.findElement(By.linkText("Apple"));
			String  url =apple.getAttribute("href");
			System.out.println(url);
		URL link = new URL(url);
		HttpURLConnection y =
			    (HttpURLConnection) link.openConnection();
			 y.setRequestMethod("HEAD");
			 y.connect();
			 int code = y.getResponseCode();
			 System.out.println(code);
			  if(code<=400)
			  {
				  System.out.println("valid");
			  }
			  else
			  {
				 System.out.println("broken");
				 
			  }
		}
		catch(Exception e)
		{
			 e.printStackTrace();
		}
		driver.close();
		}
		}
		
	


	



			
		
	

			

	


