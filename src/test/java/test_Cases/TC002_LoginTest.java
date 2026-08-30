package test_Cases;

import org.testng.annotations.Test;

import junit.framework.Assert;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyaccountPage;
import test_Base.BaseClass;

public class TC002_LoginTest extends BaseClass {
	
	@Test(groups= {"Sanity","Master"})
	public void verify_login()
	{
		logger.info("******Starting TC002_LoginTest*****");
		
		try {
		HomePage hp=new HomePage(driver);
		hp.clickmyaccount();
		hp.clicklogin();
		
		LoginPage lp=new LoginPage(driver);
		lp.email(p.getProperty("email"));
		lp.paswword(p.getProperty("password"));
		lp.loginbutton();
		
		MyaccountPage map=new MyaccountPage(driver);
		boolean targetpage=map.isMyAcoountPageexists();
		
		Assert.assertTrue(targetpage);
		}
		catch(Exception e)
		{
			Assert.fail();
		}
		logger.info("******Finished TC002_LoginTest*****");
	
	}
}
