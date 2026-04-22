package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountPage  extends BasePage{
	
	public WebDriver driver;
	
	public MyAccountPage(WebDriver driver)
	{
		super(driver);
	}
	
	//Locator
	
	@FindBy(xpath="//h2[normalize-space()='My Account']") WebElement msgHeadline;
	
	@FindBy(xpath="//a[@class='list-group-item'][normalize-space()='Logout']") WebElement btnLogout;
	
	//Actions
	
	public boolean isMyAccoutnPageExists()
	{
		return(msgHeadline.isDisplayed());
	}
	
	public void ClickLogout()
	{
		btnLogout.click();
	}

}
