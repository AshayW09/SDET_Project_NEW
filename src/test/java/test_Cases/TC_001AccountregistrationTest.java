package test_Cases;

import org.apache.commons.lang3.RandomStringUtils;
import org.testng.annotations.Test;

import junit.framework.Assert;
import pageObjects.AccountRegisterPage;
import pageObjects.HomePage;
import test_Base.BaseClass;

public class TC_001AccountregistrationTest extends BaseClass {

	
	
	
	
	@Test(groups= {"Regression","Master"})
	public void verify_account_registration()
	{
		logger.info("******Starting TC_001AccountregistrationTest******");
		try {
		HomePage hp=new HomePage(driver);
		hp.clickmyaccount();
		logger.info("Clicked on Myaccount Link.......");
		
		hp.clickregister();
		logger.info("Clicked on Register Link......");
		
		AccountRegisterPage reg=new AccountRegisterPage(driver);
		logger.info("Providing customer details....");
		reg.firstname(randomString().toUpperCase());
		reg.lastname(randomString().toUpperCase());
		reg.email(randomString()+"@gmail.com");
		reg.telephone(randomno());
		String pass=randomString();
		reg.password(pass);
		reg.Repassword(pass);
		reg.privacepolice();
		reg.Continue();
		
		logger.info("Validating Expected Message....");
		String confmsg=reg.confirmmsg();
		Assert.assertEquals(confmsg, "Your Account Has Been Created!");
		}
		
		catch(Exception e) {
			logger.error("Test Failed...");
			logger.debug("Debug logs...");
			Assert.fail();
			
		}
		
		logger.info("******Finished TC_001AccountregistrationTest****** ");
		
	}
	
	public String randomString()
	{
		String genstring=RandomStringUtils.randomAlphabetic(5);
		return genstring;
	}
	
	public String randomno()
	{
		String ranno=RandomStringUtils.randomNumeric(10);
		return ranno;
	}
}
