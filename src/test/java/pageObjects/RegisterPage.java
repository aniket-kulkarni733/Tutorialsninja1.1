package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegisterPage extends BasePage {
	
	WebDriver driver;
	
	public RegisterPage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy (xpath="//input[@id='input-firstname']")
	WebElement txtFirstname;
	
	@FindBy(xpath="//input[@id='input-lastname']")
	WebElement txtLastname;
	
	@FindBy (xpath ="//input[@id='input-email']")
	WebElement txtEmail;
	
	@FindBy (xpath="//input[@id='input-telephone']")
	WebElement txtPhone;
	
	@FindBy (xpath="//input[@id='input-password']")
	WebElement txtPassword;
	
	@FindBy (xpath="//input[@id='input-confirm']")
	WebElement txtConfpassword;

	@FindBy (xpath= "//input[@name='agree']")
	WebElement chkPrivacypolicy;
	
	@FindBy (xpath= "//input[@value='Continue']")
	WebElement btnContinue;
	
	@FindBy (xpath= "//h1[normalize-space()='Your Account Has Been Created!']")
	WebElement msgConfirmation;
	
	public void setFirstname(String fname)
	{
		txtFirstname.sendKeys(fname);
	}
	public void setLastname(String lname)
	{
		txtLastname.sendKeys(lname);
	}
	public void setEmail(String email)
	{
		txtEmail.sendKeys(email);
	}
	public void setPhone(String phone)
	{
		txtPhone.sendKeys(phone);
	}
	public void setPassword(String password)
	{
		txtPassword.sendKeys(password);
	}
	public void setConfpassword(String confpassword)
	{
		txtConfpassword.sendKeys(confpassword);
	}
	public void clickPolicy()
	{
		chkPrivacypolicy.click();
	}
	public void clickOnContinue()
	{
		btnContinue.click();
	}
	
	public String getconfirmationMsg()
	{
		try {
			return(msgConfirmation.getText());
		} catch (Exception e) {
			return(e.getMessage());
		}
		
	}
	
}
