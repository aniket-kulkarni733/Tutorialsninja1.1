package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.RegisterPage;
import testBase.BaseClass;

public class TC_001_AccountRegistrationTest extends BaseClass {
	
	@Test (groups = {"Regression","Master"})
	public void verify_account_registration()
	{
		logger.info("***** Starting TC001_AccountRegistrationTest  ****");
		logger.debug("This is a debug log message");
		
		try {
			HomePage hp = new HomePage(driver);
			hp.clickMyaccount();
			logger.info("Clicked on MyAccount Link..");
			
			hp.clickRegister();
			logger.info("Clicked on Register Link..");
			
			RegisterPage rp = new RegisterPage(driver);
			
			logger.info("Providing customer details...");
			rp.setFirstname(randomString().toUpperCase());
			rp.setLastname(randomString().toUpperCase());
			rp.setEmail(randomString() + "@gmail.com");
			rp.setPhone(randomNumber());
			
			String password = randomAlphanumeric();
			rp.setPassword(password);
			rp.setConfpassword(password);
			rp.clickPolicy();
			rp.clickOnContinue();
			
			logger.info("Validating expected message..");
			
			String msg = rp.getconfirmationMsg();
			
			if (msg.equals("Your Account Has Been Created!"))
			{
				Assert.assertTrue(true);
				logger.info("Test Passed...");
			}
			else
			{
				logger.error("Test failed..");
				logger.debug("Debug logs..");
				Assert.assertTrue(false);
			}
		} 
		catch (Exception e) {
		
			Assert.fail();
		}
		finally
		{
			logger.info("***** Finished TC001_AccountRegistrationTest *****");
		}
	}

}
