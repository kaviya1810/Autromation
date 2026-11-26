package Assertion;

import org.testng.Assert;
import org.testng.annotations.Test;

public class dependncewrong {
	@Test(priority=1)
	void openapp()
	{
	Assert.assertTrue(true);
	}
 
	@Test(priority=2)
	void loginn()
	{
	Assert.assertTrue(false);
	}
 
 
	@Test(priority=3)
	void search()
	{
	Assert.assertTrue(false);
	}
 
	@Test(priority=4)
	void advsearch()
	{
	Assert.assertTrue(true);
	}
 
	@Test(priority=5)
	void logout()
	{
	Assert.assertTrue(true);
	}

}
