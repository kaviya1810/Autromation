package Table;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		int rows=driver.findElements(By.xpath("//table[@name='BookTable']//tr")).size();
		System.out.println("No of rows="+rows);	
		int column=driver.findElements(By.xpath("//table[@name='BookTable']//th")).size();
		System.out.println("No of colum = " + column);
	WebElement table1= driver.findElement(By.xpath("(//table/tbody/tr)[1]"));
		String r1=table1.getText();
			System.out.println(r1);
			WebElement table2= driver.findElement(By.xpath("(//table/tbody/tr)[2]"));
			String r2=table2.getText();
				System.out.println(r2);			
				WebElement table3= driver.findElement(By.xpath("(//table/tbody/tr)[3]"));
				String r3=table3.getText();
				System.out.println(r3);		
				WebElement table4= driver.findElement(By.xpath("(//table/tbody/tr)[4]"));
				String r4=table4.getText();
				System.out.println(r4);	
				WebElement table5= driver.findElement(By.xpath("(//table/tbody/tr)[5]"));
				String r5=table5.getText();
				System.out.println(r5);	
				WebElement table6= driver.findElement(By.xpath("(//table/tbody/tr)[6]"));
				String r6=table6.getText();
				System.out.println(r6);	
				WebElement table7= driver.findElement(By.xpath("(//table/tbody/tr)[7]"));
				String r7=table7.getText();
				System.out.println(r7);	
			
	}	

}
