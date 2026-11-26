package Table;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriver driver= new ChromeDriver();
driver.get("https://testautomationpractice.blogspot.com/");
driver.manage().window().maximize();
int row=driver.findElements(By.xpath("//table[@id='taskTable']//tr")).size();
System.out.println("No of  rows ="+ row);
int column =driver.findElements(By.xpath("//table[@id='taskTable']//th")).size();
System.out.println("No of  column ="+column);
System.out.println("Name"+"\t"+"Disk (MB/s)"+"\t"+"Memory (MB)"+"\t"+"CPU (%)"+"\"t"+"Network (Mbps)"+"\t");
for(int r=2;r<=row;r++)
{
for(int c=1;c<=column;c++)
{
	String value = driver.findElement(
		    By.xpath("//table[@id='taskTable']//tr["+r+"]/td["+c+"]")
		).getText();
	System.out.print(value + "\t");

}
System.out.println();
}
	}
}






