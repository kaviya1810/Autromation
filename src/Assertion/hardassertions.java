package Assertion;

import org.testng.Assert;
import org.testng.annotations.Test;

public class hardassertions {
	@Test
	void test_hardassertions()
	{
		System.out.println("testign.....");
		System.out.println("testign.....");
		
		//Assert.assertEquals(1, 2); //hard assertion
		Assert.assertEquals(1, 1);
		System.out.println("testing....");
		System.out.println("testing....");
	}
 
}
