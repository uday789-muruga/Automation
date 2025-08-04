package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegisterPage extends BasePage{
	
	public RegisterPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath="//input[@id='input-firstname']") 
	WebElement txtFirstname;

	@FindBy(xpath="//input[@id='input-lastname']") 
	WebElement txtLasttname;

	@FindBy(xpath="//input[@id='input-email']") 
	WebElement txtEmail;

	@FindBy(xpath="//input[@id='input-telephone']") 
	WebElement txtTelephone;

	@FindBy(xpath="//input[@id='input-password']") 
	WebElement txtPassword;

	@FindBy(xpath="//input[@id='input-confirm']") 
	WebElement txtConfirmPassword;

	@FindBy(xpath="//input[@name='agree']") 
	WebElement chkdPolicy;

	@FindBy(xpath="//input[@value='Continue']") 
	WebElement btnContinue;

	@FindBy(xpath = "//h1[normalize-space()='Your Account Has Been Created!']")
	WebElement msgConfirmation;

	public void fname(String fname) {
		txtFirstname.sendKeys(fname);
	}
	
	public void lname(String lname) {
		txtLasttname.sendKeys(lname);
	}
	
	public void email(String email) {
		txtEmail.sendKeys(email);
	}
	
	public void telephone(String telephone) {
		txtTelephone.sendKeys(telephone);
	}
	

	public void password(String password) {
		txtPassword.sendKeys(password);
	}
	
	public void confirmPass(String conformPass) {
		txtConfirmPassword.sendKeys(conformPass);
	}
	
	public void setPrivacyPolicy() {
		chkdPolicy.click();

	}

	public void clickContinue() {
		//sol1 
		btnContinue.click();
	}
	
	public String getConfirmationMsg() {
		try {
			return (msgConfirmation.getText());
		} catch (Exception e) {
			return (e.getMessage());

		}

	}

}
