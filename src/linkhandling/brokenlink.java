package linkhandling;

import java.net.HttpURLConnection;
import java.net.URL;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class brokenlink {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		 
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();

        try {

            // Locate Dell link
            WebElement dellLink = driver.findElement(By.linkText("Errorcode 401"));

            // Get href value
            String url = dellLink.getAttribute("href");

            System.out.println("URL: " + url);

            // Create URL object
            URL link = new URL(url);

            // Open connection
            HttpURLConnection conn = (HttpURLConnection) link.openConnection();

            conn.setRequestMethod("HEAD");
            conn.connect();

            int responseCode = conn.getResponseCode();

            System.out.println("Response Code: " + responseCode);

            if(responseCode >= 400)
            {
                System.out.println("Broken Link");
            }
            else
            {
                System.out.println("Valid Link");
            }

        }
        catch(Exception e)
        {
            e.printStackTrace();
        }

       // driver.quit();



	}



	}


