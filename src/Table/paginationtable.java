package Table;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class paginationtable {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		  WebDriver driver = new ChromeDriver();
		  
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	        driver.manage().window().maximize();

	        driver.get("https://testautomationpractice.blogspot.com/");

	        // Total number of pages
	        int totalPages = driver.findElements(By.xpath("//ul[@id='pagination']/li")).size();

	        System.out.println("Total Pages : " + totalPages);

	        // Loop through all pages
	        for (int p = 1; p <= totalPages; p++) {

	            // Click page number
	            driver.findElement(By.xpath("//ul[@id='pagination']/li[" + p + "]")).click();

	            Thread.sleep(1000);

	            // Get all rows
	            List<WebElement> rows = driver.findElements(By.xpath("//table[@id='productTable']/tbody/tr"));//list execute in same order 
	            // Loop through rows     
	            for (int r = 1; r <= rows.size(); r++) {

	                // Get all columns
	                List<WebElement> cols = driver.findElements(By.xpath("//table[@id='productTable']/tbody/tr[" + r + "]/td"));

	                for (int c = 1; c <= cols.size(); c++) {

	                    String value = driver.findElement(By.xpath("//table[@id='productTable']/tbody/tr[" + r + "]/td[" + c + "]")).getText();

	                    System.out.print(value + "\t");
	                }

	                System.out.println();
	            }

	            System.out.println("-----------------------------");
	        }

	     


	}

}
