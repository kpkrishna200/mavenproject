package testpkg;

import org.testng.annotations.Test;

import basepkg.KeralapropertyBase;

public class KeralapropertyTest extends KeralapropertyBase{

	@Test(priority = 0)
	public void loginTest() throws Exception
	{
		kp.setValues("abcd12@gmail.com", "abc123");
		kp.buttonClick();
		Thread.sleep(2000);
		
		
	}
}
