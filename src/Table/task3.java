package Table;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class task3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver= new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		int row = driver.findElements(By.xpath("//table[@id='taskTable']//tr")
			).size();
			 
			for (int r = 0; r <= row; r++) {
			 
			    List<WebElement> cells = driver.findElements(By.xpath("//table[@id='taskTable']//tr[" + r + "]/td")
			    );
			 
			    for (int c = 1; c <= cells.size(); c++) {
			 
			        String value = driver.findElement(By.xpath("//table[@id='taskTable']//tr[" + r + "]/td[" + c + "]")).getText();
			 
			        System.out.print(value + "\t");
			    }
			 
			    System.out.println();
			}
			
	}

}
