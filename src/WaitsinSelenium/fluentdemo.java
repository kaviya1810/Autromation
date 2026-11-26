package WaitsinSelenium;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

public class fluentdemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();       

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        // Create a FluentWait object
        FluentWait<WebDriver> wait = new FluentWait<>(driver)// need to create obj

                .withTimeout(Duration.ofSeconds(20))          // total wait time

                .pollingEvery(Duration.ofSeconds(2))          // check every 2 seconds

                .ignoring(NoSuchElementException.class);      // ignore if element not found yet



WebElement textusername=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Username']")));

textusername.sendKeys("Admin");



WebElement textpwd=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Password']")));

textpwd.sendKeys("admin123");



WebElement loginButton=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Login']")));

loginButton.click();
	}

}
