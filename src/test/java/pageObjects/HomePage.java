package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {
	
	WebDriver driver;
	
	//Construct extended from BasePage
	
	public HomePage(WebDriver driver)
	{
		super(driver);
	}
	
	
	
	//Locators 
	
	@FindBy(xpath="//span[normalize-space()='My Account']") WebElement lnkMyAccount;
	@FindBy(xpath="//a[normalize-space()='Register']") WebElement lnkRegister;
	@FindBy(xpath="//a[normalize-space()='Login']") WebElement lnkLogin;
	
	//Actions
	
	public void ClickMyAccount()
	{
		lnkMyAccount.click();
	}
	
	public  void ClickRegister()
	{
		lnkRegister.click();
	}
	
	public void ClickLogin()
	{
		lnkLogin.click();
	}
	

}
