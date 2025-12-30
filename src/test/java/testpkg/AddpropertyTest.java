package testpkg;


import org.testng.annotations.Test;

import basepkg.KeralapropertyBase;


public class AddpropertyTest extends KeralapropertyBase {

	@Test(priority = 0)
	public void addTest() throws Exception  
	{
	Thread.sleep(2000);
	ap.addClick();
	}
	
	@Test(priority = 1)
	public void fordropTest() throws Exception  
	{
	Thread.sleep(2000);
	ap.dropDown("rent");
	
	
	}
	
	@Test(priority = 2)
	public void plandropTest() throws Exception 
	{
	
	Thread.sleep(2000);
	ap.plandropDown("featured");
	
	}
	
	@Test(priority = 3)
	public void labelTest()
	{
		ap.labelmthd("label");
	}
	
	@Test(priority = 4)
	public void categoryTest()
	{
		ap.categorydropDown("10");
	}
	
	@Test(priority = 5)
	public void priceTest()
	{
		ap.pricemthd("3000");
	}
	
	@Test(priority = 6)
	public void bedsTest()
	{
		ap.bedmthd("6");
	}
	
	@Test(priority = 7)
	public void bathsTest()
	{
		ap.bathmthd("12");
	}
	
	@Test(priority = 8)
	public void distTest() 
	{
		ap.distdropDown("14");
		
	}
	
	@Test(priority = 9)
	public void locationTest() throws Exception 
	{
		Thread.sleep(2000);
		ap.locationdropDown("Kasaragod");
	}
	
	@Test(priority = 10)
	public void addressTest()
	{
		ap.addressmthd("panuthara(h)m g road kakkanad");
	}
	
	@Test(priority = 11)
	public void titleTest()
	{
		ap.titlemthd("property");
	}
	
	@Test(priority = 12)
	public void summaryTest() 
	{
		
		ap.summarymthd("property hhgfddgcjb");
	}
	
	@Test(priority = 13)
	public void linkTest()
	{
		
		ap.linksmthd();
		
	}
	
	@Test(priority = 14)
	public void loginmsg()
	{
		String actual=driver.getTitle();
		String exp="Real Estate Properties in Kerala - Buy, Sell, Rent | Kerala Property ";
		if(actual.equalsIgnoreCase(exp))
		{
			System.out.println("successfull");
		}
		else
		{
			System.out.println("not logined");
		}
	}
	
	
}
