package day1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class browercommad {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Open a browser
		WebDriver driver = new ChromeDriver();
		//Open a URL
		driver. get("https://www.mycontactform.com/");
		//Get page title

		String title = driver.getTitle();
		System.out.println(title);
		//Get current URL

		String url = driver.getCurrentUrl();
	System.out.println(url);
	//Get page source(html source)

	String source = driver.getPageSource();
System.out.println(source);
//Close current browser window

driver.close();


// or
//Close all browser windows (end session)

driver. quit();
	}

}
