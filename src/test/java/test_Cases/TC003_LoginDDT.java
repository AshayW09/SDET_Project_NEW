package test_Cases;

import org.testng.annotations.Test;

import junit.framework.Assert;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyaccountPage;
import test_Base.BaseClass;
import utilits.DataProviders;

public class TC003_LoginDDT extends BaseClass {
	
	@Test(dataProvider="LoginData", dataProviderClass=DataProviders.class,groups="Dataprovider")// getting data provider from different 
	public void verify_loginDDT(String email, String pwd, String exp) {
		
		logger.info("********Started TC003_LoginDDT*********");
		try
		{
		HomePage hp=new HomePage(driver);
		hp.clickmyaccount();
		hp.clicklogin();
		
		LoginPage lp=new LoginPage(driver);
		lp.email(email);
		lp.paswword(pwd);
		lp.loginbutton();
		
		MyaccountPage map=new MyaccountPage(driver);
		boolean targetpage=map.isMyAcoountPageexists();
		
		if(exp.equalsIgnoreCase("valid"))
		{
			if(targetpage==true)
			{
				Assert.assertTrue(true);
				map.logout();
			}
			else
			{
				Assert.assertTrue(false);
			}
		}
		if(exp.equalsIgnoreCase("invalid")) {
			if(targetpage==true)
			{
				map.logout();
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
		logger.info("********Finished TC003_LoginDDT*********");
	}
}
