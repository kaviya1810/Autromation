package Annotation;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class task {
	@BeforeSuite
	void  login()
	{
		System .out.println("login");		
		
	}
	@BeforeTest
	void search()
	{
		System .out.println(" search");	
	}
	@BeforeMethod
	
	void logout()
	{
		System.out.println("logout");
	}
	
	@Test
	void login2()
	{
	System.out.println("login2");	
	}
	@AfterMethod
	void adv()
	{
		System.out.println("advancesearch");
	
	}
	@AfterSuite
	void logout1()
	{
		System.out.println("logout1");
	}
	
}
