package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegisterPage extends BasePage {

	public AccountRegisterPage(WebDriver driver) {
		
		super(driver);
	}

	
	@FindBy(xpath="//input[@name='firstname']")
	WebElement txtFirstname;
	
	@FindBy(xpath="//input[@name='lastname']")
	WebElement txtlastname;
	
	@FindBy(xpath="//input[@name='email']")
	WebElement txtEmail;
	
	@FindBy(xpath="//input[@name='password']")
	WebElement txtPassword;
	
	@FindBy(xpath="//input[@type='submit']")
	WebElement btnSubmit;
	
	@FindBy(xpath="//input[@name='agree']")
	WebElement checkpolice;
	
	@FindBy(xpath="//h1[normalize-space()='Your Account Has Been Created!']")
	WebElement msgconfirmation;
	
	@FindBy(xpath="//input[@name='telephone']")
	WebElement txttelephone;
	
	@FindBy(xpath="//input[@name='confirm']")
	WebElement reenterpass;
	
	public void firstname(String fname)
	{
		txtFirstname.sendKeys(fname);
	}
	
	public void lastname(String lname)
	{
		txtlastname.sendKeys(lname);
	}
	
	public void email(String mail)
	{
		txtEmail.sendKeys(mail);
	}
	
	public void password(String pass)
	{
		txtPassword.sendKeys(pass);
	}
	
	public void Repassword(String word)
	{
		reenterpass.sendKeys(word);
	}
	
	public void Continue()
	{
		btnSubmit.click();
	}
	
	public void telephone(String tel)
	{
		txttelephone.sendKeys(tel);
	}
	
	public void privacepolice() {
		checkpolice.click();
	}
	
	public  String confirmmsg() {
	try {
		return(msgconfirmation.getText());
	}
	catch(Exception e){
		return (e.getMessage());
	}
	}
}
