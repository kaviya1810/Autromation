package Assertion;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class softassertion {
	@Test
	void test_softassertion()
	{
		System.out.println("testign.....");
		System.out.println("testign.....");
		
		SoftAssert sa=new SoftAssert();
		
		sa.assertEquals(1, 2); //soft assertion can  call by obj 
		
		System.out.println("testing....");
		System.out.println("testing....");
		
		sa.assertAll(); // mandatory
	}
 

}
