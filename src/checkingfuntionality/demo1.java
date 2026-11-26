package checkingfuntionality;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class demo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriver driver=new ChromeDriver();

		

		//driver.get("https://demo.nopcommerce.com/register");
driver.get("https://www.mycontactform.com/samples.php");

		driver.manage().window().maximize();

		

		//isDisplayed()

WebElement logo=driver.findElement(By.xpath("//input[@value='0']"));
		System.out.println("Display status of logo:"+logo.isDisplayed()); //true marketing department 

		//or

	/*boolean status=driver.findElement(By.xpath("//input[@value='0']")).isDisplayed();

	//	System.out.println("Display status:"+ status);	

		//isEnabled()

	WebElement fristname=driver.findElement(By.xpath("//input[@name='q5']"));//Check Box - Single Answer

		System.out.println(fristname.isEnabled());
//  or
		
		 //boolean status=driver.findElement(By.xpath("//input[@name='q5']")).isEnabled();

		System.out.println("Enable status:"+status);  //true	*/

		//isSelected

		WebElement male_rd=driver.findElement(By.xpath("//input[@value='First Option']"));//First Option

		WebElement female_rd=driver.findElement(By.xpath("//input[@value='Second Option']"));	//Second Option	

		System.out.println("Before selection...............");

		System.out.println(male_rd.isSelected()); //false

		System.out.println(female_rd.isSelected()); //false		

		System.out.println("After selecting male...");

		//male_rd.click(); // select male radio button //First Option 
		female_rd.click();//Second Option	
		System.out.println(male_rd.isSelected()); // true

		System.out.println(female_rd.isSelected()); //false	

		
		
		/*System.out.println("After selecting female...");

		female_rd.click(); // select female radio button
		System.out.println(male_rd.isSelected()); // false
		System.out.println(female_rd.isSelected()); //true	

		boolean newsletterstatus=driver.findElement(By.xpath("//input[@id='Newsletter']")).isSelected();

		System.out.println("News letter checkbos status:"+newsletterstatus );  //true*/

	}

}
