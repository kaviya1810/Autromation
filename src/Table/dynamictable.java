package Table;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class dynamictable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		 
        driver.manage().window().maximize();

        driver.get("https://testautomationpractice.blogspot.com/");
 
        WebElement table = driver.findElement(By.id("taskTable"));
 
        List<WebElement> rows =table.findElements(By.xpath(".//tr"));
 
        System.out.println("No of rows = " + rows.size());
 
        for (int r = 0; r < rows.size(); r++) {
 
            List<WebElement> cells = rows.get(r).findElements(By.xpath("./th | ./td"));
 
            for (int c = 0; c < cells.size(); c++) {

                System.out.print(

                        cells.get(c).getText() + "\t");

            }
 
            System.out.println();

        }
 
        driver.quit();
 
	}

}
