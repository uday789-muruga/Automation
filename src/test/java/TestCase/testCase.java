package TestCase;



import static org.testng.Assert.fail;

import org.testng.Assert;
import org.testng.annotations.Test;

import Baseclass.baseClass;
import PageObjects.HomePage1;
import PageObjects.RegisterPage;

public class testCase extends baseClass{
	
	
		@Test(groups={"Regression","Master"})
		public void verify_account_registration()
		{
			logger.info("*** starting Test Case ***");
			
			try {
			HomePage1 hp=new HomePage1(driver);
			hp.myAccount();
			logger.info("*** Clicked My account ***");
			hp.Register();
			logger.info("*** Clicked register ***");
			RegisterPage rg=new RegisterPage(driver);
			
			rg.fname(randomeString().toUpperCase());
			rg.lname(randomeString().toUpperCase());
			rg.email(randomeString()+"@gmail.com");// randomly generated the email
			rg.telephone(randomeNumber());
			
			String password=randomAlphaNumeric();
			
			rg.password(password);
			rg.confirmPass(password);
			
			rg.setPrivacyPolicy();
			rg.clickContinue();


			logger.info("Validating expected message..");
			
			String confmsg = rg.getConfirmationMsg();
			if(confmsg.equals("Your Account Has Been Created!")) {
				Assert.assertTrue(true);
				
			}
			else {
				logger.error("Test filed");
				logger.debug("debug logs");
				Assert.assertTrue(false);
			}
			}
			catch (Exception e)
			{
				Assert.fail();
			} 
			
			
	
		}
		
}
