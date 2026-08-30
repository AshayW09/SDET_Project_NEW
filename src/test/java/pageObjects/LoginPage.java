package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

	public LoginPage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//input[@name='email']")
	WebElement txtemailaddress;
	
	@FindBy(xpath="//input[@name='password']")
	WebElement txtpaswword;
	
	@FindBy(xpath="//input[@value='Login']")
	WebElement txtlogin;
	
	public void email(String email)
	{
		txtemailaddress.sendKeys(email);
	}
	
	public void paswword(String pass)
	{
		txtpaswword.sendKeys(pass);
	}
	
	public void loginbutton()
	{
		txtlogin.click();
	}
	
}


