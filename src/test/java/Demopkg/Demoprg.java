package Demopkg;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Demoprg {

	
		
		ChromeDriver driver;
		
		@BeforeTest
		public void setUp()
		{
			driver=new ChromeDriver();
			driver.get("https://www.facebook.com");
		}
		
		@Test
		public void test()
		{
			String title=driver.getTitle();
			System.out.println(title);
			

	}

}
