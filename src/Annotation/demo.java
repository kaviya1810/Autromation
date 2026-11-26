package Annotation;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class demo {
	@BeforeSuite
	void BS()
	{
		System.out.println("this is before suite");
 
	}
	@AfterSuite
	void AS()
	{
		System.out.println("this is after suite");
 
	}
	
	@BeforeTest
	void bt()
	{
		System.out.println("this is before test");
 
	}
	@AfterTest
	void at()
	{
		System.out.println("this is after test");
 
	}
	@BeforeClass
	void BC()
	{
		System.out.println("this is before class");
	}
	@AfterClass
	void AC()
	{
		System.out.println("this is after class");
 
	}
	@Test(priority=1)
	void testsearch()
	{
		System.out.println("this is search");
	}
	
	@BeforeMethod
	void BM() {
		System.out.println("this is before method");
		
	}
	@AfterMethod
	void AM()
	{
		System.out.println("this is after method");
	}



}
