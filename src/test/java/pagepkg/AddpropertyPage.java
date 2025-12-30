package pagepkg;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class AddpropertyPage {

WebDriver driver;
	
	@FindBy(xpath = "/html/body/div[3]/div/div/div[1]/div/ul/li[3]/a")
	WebElement add;
	@FindBy(id = "proptype")
	WebElement fordropdown;
	@FindBy(id = "listtype")
	WebElement plandropdown;
	@FindBy(id = "proplabel")
	WebElement label;
	@FindBy(id = "propcategory")
	WebElement category;
	@FindBy(id = "propcost")
	WebElement price;
	@FindBy(id = "propbeds")
	WebElement beds;
	@FindBy(id = "propbaths")
	WebElement baths;
	@FindBy(id = "district")
	WebElement district;
	@FindBy(name = "proplocation")
	WebElement location;
	@FindBy(name = "propaddress")
	WebElement address;
	@FindBy(id = "introlabel")
	WebElement title;
	@FindBy(xpath = "/html/body")
	WebElement summary;
	@FindBy(xpath = "//iframe")
	WebElement frame;
	@FindBy(tagName = "a")
	List<WebElement> links;
	
	public AddpropertyPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	

	public void addClick()
	{
		add.click();
		
	}
	
	public void dropDown(String value)
	{
		Select fordrop=new Select(fordropdown);
		fordrop.selectByValue(value);	
		
		
	}

	public void plandropDown(String value)
	{	
		
		Select plandrop=new Select(plandropdown);
		plandrop.selectByValue(value);
	}
	
	public void labelmthd(String labelvalue)
	{
		label.sendKeys(labelvalue);
	}
	
	public void categorydropDown(String value)
	{	
		
		Select categorydrop=new Select(category);
		categorydrop.selectByValue(value);
	}
	
	public void pricemthd(String pricevalue)
	{
		price.sendKeys(pricevalue);
	}
	
	public void bedmthd(String bedvalue)
	{
		beds.sendKeys(bedvalue);
	}
	
	public void bathmthd(String bathvalue)
	{
		baths.sendKeys(bathvalue);
	}
	
	public void distdropDown(String value)
	{	
		
		Select districtdrop=new Select(district);
		districtdrop.selectByValue(value);
	}
	
	public void locationdropDown(String value)
	{	
		
		Select locationdrop=new Select(location);
		locationdrop.selectByVisibleText(value);
	}
	
	public void addressmthd(String value)
	{
		baths.sendKeys(value);
	}
	
	public void titlemthd(String value)
	{
		baths.sendKeys(value);
	}
	
	public void summarymthd(String value)
	{
		driver.switchTo().frame(frame);
		
		summary.sendKeys(value);
	}
	
	public void linksmthd()
	{
		System.out.println(links.size());
	}
	
	
	
}
