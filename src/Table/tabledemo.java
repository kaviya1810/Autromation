package Table;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class tabledemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver =new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			String tbURL="https://demo.guru99.com/test/accessing-nested-table.html";
			driver.get(tbURL);
			driver.manage().window().maximize();
			int rows=driver.findElements(By.xpath("(//table/tbody/tr)")).size();
			System.out.println(rows);
			
			WebElement Secondcell=driver.findElement(By.xpath("(//table/tbody/tr)[4]/td[2]"));
	        String Actualvalue=Secondcell.getText();
	 
			System.out.println(Actualvalue);
	 
			String Expectedvalue="11-ll-12";
	 
			if(Actualvalue.equals(Expectedvalue))
	 
			{
	 
			System.out.println("Matched");
	 
			}
	 
			else
	 
			{
	 
			System.out.println("Notmatched");
	 
			}
	 
	 
		}

}
