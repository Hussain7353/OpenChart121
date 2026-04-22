package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC002_LoginTest extends BaseClass {
	
	@Test(groups={"Regression","Master"})
	public void verifylogin()
	{
		logger.info("********Starting TC002_LoginTest*********");
		try
		{
		HomePage hp=new HomePage(driver);
		hp.ClickMyAccount();
		hp.ClickLogin();
		
		LoginPage lp=new LoginPage(driver);
		lp.setEmailID(p.getProperty("email"));
		lp.setPassword(p.getProperty("password"));
		lp.Clicklogin();
		
		MyAccountPage macc=new MyAccountPage(driver);
		boolean target= macc.isMyAccoutnPageExists();
		
		Assert.assertEquals(target, true);
		}
		catch(Exception e)
		{
			Assert.fail();
		}
		logger.info("********Finished TC002_LoginTest*********");
		
	}
	
	

}
