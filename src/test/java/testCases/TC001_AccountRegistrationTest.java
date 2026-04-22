package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass{
	
	
	
	@Test(groups={"Sanity","Master"})
	public void Verify_account_registration()
	{
		//logger.info("******** Starting TC001_AccountRegistrationTest********* ");
		try
		{
		
		HomePage hp=new HomePage(driver);
		hp.ClickMyAccount();
		
		//logger.info("******** Clicked on MyAccount ********* ");
		hp.ClickRegister();
		//logger.info("******** Clicked on Register ********* ");
		
		AccountRegistrationPage regpage=new AccountRegistrationPage(driver);
		
		//logger.info("******** Providing Customer Details ********* ");
		regpage.setFirstName(randomString());
		regpage.setLastName(randomString());
		regpage.setEmail(randomString()+"@gmail.com");
		regpage.setTelephone(randomNumber());
		
		String Password=RandomAlpaNumaric();
		regpage.setPassword(Password);
		regpage.setConfirmPassword(Password);
		regpage.clickPolicy();
		regpage.clickContinue();
		
		//logger.info("******** Validating Expected Message ********* ");
		
		Assert.assertEquals(regpage.getConfermationmsg(), "Your Account Has Been Created!");
		}
		catch(Exception e)
		{
			//logger.error("Test Failed.... ");
			//logger.debug("Debug logs...");
			Assert.fail();
		}
		
		//logger.info("******** Finished TC001_AccountRegistrationTest*********");
	}
	
	
	
}
