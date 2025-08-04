package TestCase;

import org.testng.Assert;
import org.testng.annotations.Test;



import Baseclass.baseClass;
import PageObjects.HomePage1;
import PageObjects.LoginPage;
import PageObjects.MyAccount;

public class Login_Test extends baseClass {

	@Test(groups={"Sanity","Master"})
	public void verify() {
		logger.info("------Starting test ");
		
		try {
		HomePage1 h=new HomePage1(driver);
		h.myAccount();
		h.login();
		
		LoginPage l=new LoginPage(driver);
		l.setEmail(p.getProperty("email"));
		l.setPassword(p.getProperty("password"));
		l.clickLogin();
		
		MyAccount my=new MyAccount(driver);
		boolean target=my.isMyAccountPageExist();
		
		Assert.assertEquals(target,true,"Login failed");
		}catch(Exception e) {
			Assert.fail();
		}
		logger.info("-----finised test");
		
	}
	
	
	
}
