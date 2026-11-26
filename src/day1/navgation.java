package day1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class navgation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.mycontactform.com");
driver.get("https://www.google.com/?zx=1790752872787");

//Navigate to a URL

driver.navigate().to("https://www.mycontactform.com");
//Go back

driver. navigate().back();
//Go forward
driver.navigate().forward();
//Refresh page
driver.navigate().refresh();

	}

}
