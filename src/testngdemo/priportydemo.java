package testngdemo;
import org.testng.annotations.Test;
public class priportydemo {
	 @Test(priority=1)//before  all medthod all cases  are test
		void login()
		{
			System.out.println("this is login");
		}
	 @Test(priority=2)
	void advsearch()
		{
			System.out.println("this is advanced search");
		}
		
	 @Test(priority=3)
		void search()
		{
			System.out.println("this is search");
		}
	 @Test(priority=4)
		void logout()
		{
			System.out.println("this is logout");
		}
	 

}
