package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class KeralapropertyPage {

WebDriver driver;
	
	@FindBy(id = "ulogin")
	WebElement username;
	@FindBy(id = "upass")
	WebElement password;
	@FindBy(id = "sub_logbtn")
	WebElement button;
		
	public KeralapropertyPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void setValues(String user,String pass)
	{
		username.sendKeys(user);
		password.sendKeys(pass);
	}
	
	public void buttonClick()
	{
		button.click();
		
	}
	
}
