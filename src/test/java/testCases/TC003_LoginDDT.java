package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC003_LoginDDT extends BaseClass{
	
	@Test (dataProvider="LoginData", dataProviderClass=DataProviders.class,groups={"DataDriven"})
	public void Verify_loginDDT(String email,String pwd,String Exp) throws InterruptedException
	{
		//logger.info("*********Started TC003_LoginDDT********** ");
		try {
		HomePage hp=new HomePage(driver);
		hp.ClickMyAccount();
		hp.ClickLogin();
		
		LoginPage lp=new LoginPage(driver);
		lp.setEmailID(email);
		lp.setPassword(pwd);
		lp.Clicklogin();
		
		MyAccountPage macc=new MyAccountPage(driver);
		boolean target= macc.isMyAccoutnPageExists();
		
		if(Exp.equalsIgnoreCase("Valid"))
		{
			if(target==true)
			{
			macc.ClickLogout();
			Assert.assertTrue(true);
			}
			else
			{
				Assert.assertTrue(false);
			}
		}
		
		if(Exp.equalsIgnoreCase("Invalid"))
		{
			if(target==true)
			{
				macc.ClickLogout();
				Assert.assertTrue(false);
			}
			else
			{
				Assert.assertTrue(true);
			}
		}
		
		}
		catch(Exception e)
		{
			Assert.fail();
		}
		Thread.sleep(3000);
		//logger.info("*********Finished TC003_LoginDDT********** ");
			

	
	}
}
