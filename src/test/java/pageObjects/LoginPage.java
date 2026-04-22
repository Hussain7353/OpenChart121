package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {
	
  public WebDriver driver;
	
	public LoginPage(WebDriver driver)
	{
		super(driver);
	}
	
	//Locators 
	
	@FindBy(xpath="//input[@id='input-email']") WebElement txtEmail; 
	@FindBy(xpath="//input[@id='input-password']") WebElement txtPassword;
	@FindBy(xpath="//input[@value='Login']") WebElement btnLogin;
	
	
	
	//Actions 
	
	public void setEmailID(String email)
	{
		txtEmail.sendKeys(email);
	}
	
	public void setPassword(String pwd)
	{
		txtPassword.sendKeys(pwd);
	}
	
	public void  Clicklogin()
	{
		btnLogin.click();
	}
	
	
	
	

}
