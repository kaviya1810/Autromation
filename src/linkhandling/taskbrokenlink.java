package linkhandling;

import java.net.HttpURLConnection;
import java.net.URL;

import javax.net.ssl.HttpsURLConnection;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class taskbrokenlink {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com");
		driver.manage().window().maximize();
		try
		{
			WebElement error = driver.findElement(By.linkText("Errorcode 502"));
			String url=error.getAttribute("href");
			System.out.println(url);
			URL link =new URL(url);
			HttpURLConnection conn = (HttpURLConnection) link.openConnection();

            conn.setRequestMethod("HEAD");
            conn.connect();

		int code =conn.getResponseCode();
		System.out.println(code);
		if(code>=400)
		{
			System.out.println("broken");
					
		}
		else
		{
			System.out.println("valid");
		}
		}
		catch(Exception e)
		
		{
			e.printStackTrace();
		}
		
	driver.close();
		}

	}


