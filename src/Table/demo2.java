package Table;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class demo2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//1) find total number of rows in a table
		int rows=driver.findElements(By.xpath("//table[@name='BookTable']//tr")).size(); //multiple table
		//int rows=driver.findElements(By.tagName("tr")).size();  // single table
		
		System.out.println("Number of rows:"+rows);  //7
		
		//2) find total number of columns in a table
		
		int cols=driver.findElements(By.xpath("//table[@name='BookTable']//th")).size(); //multiple tables
		//int cols=driver.findElements(By.tagName("th")).size();  //single table
					
		System.out.println("Number of columsn is:"+cols); //4
		WebElement Secondcell=driver.findElement(By.xpath("(//table/tbody/tr)[1]"));
		
		 String Actualvalue=Secondcell.getText();
		 
			System.out.println(Actualvalue);
	 


	}

}
