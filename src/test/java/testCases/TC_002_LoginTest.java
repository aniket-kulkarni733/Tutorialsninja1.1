package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC_002_LoginTest extends BaseClass{
	
	@Test (groups = {"Sanity","Master"})
	public void verifyLogin()
	{
		logger.info("*******TC_002_LoginTest started*********");
		try
		{
		HomePage hp = new HomePage(driver);
		hp.clickMyaccount();
		hp.clickLogin();
		
		LoginPage lp = new LoginPage(driver);
		lp.setEmail(pr.getProperty("email"));
		lp.setPassword(pr.getProperty("password"));
		lp.clickLoginButton();
		
		MyAccountPage macc = new MyAccountPage(driver);
		boolean targetPage = macc.isMyAcctPageDisplayed();
		
		Assert.assertTrue(targetPage);
		}
		catch(Exception e)
		{
			Assert.fail();
		}
		
		logger.info("*******TC_002_LoginTest finished*********");
	}

}
