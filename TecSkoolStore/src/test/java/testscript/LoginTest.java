package testscript;

import org.testng.Assert;
import org.testng.annotations.Test;

import dataprovider.inputDataSet;
import pages.LoginPage;

public class LoginTest extends Base {
	
	@Test(dataProvider = "loginData", dataProviderClass = inputDataSet.class)
	public void userLoginWithValidCredentials(String email, String password, String fullName) {
		LoginPage loginpage = new LoginPage(driver);
		loginpage.clickingAccountOption();
		loginpage.enteringLoginEmailCredential(email);
		loginpage.enteringLoginPasswordCredential(password);
		boolean confirmReg = loginpage.validateSuccessfullRegistration();
		Assert.assertTrue(confirmReg, fullName);
	}
}
