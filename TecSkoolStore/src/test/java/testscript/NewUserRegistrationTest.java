package testscript;

import org.testng.Assert;
import org.testng.annotations.Test;


import dataprovider.inputDataSet;
import pages.NewUserRegistrationPage;

public class NewUserRegistrationTest extends Base{
	
	@Test(dataProvider = "registerData", dataProviderClass = inputDataSet.class)
	public void newUserRegistration(String fullName, String email, String password) {
		//System.out.println("Registering with: " + fullName + " / " + password + " / " + email);
		NewUserRegistrationPage newuserregistrationpage = new NewUserRegistrationPage(driver);
		newuserregistrationpage.clickAccountsBtn();
		newuserregistrationpage.clickRegisterHereButton();
		newuserregistrationpage.enterFullName(fullName);
		newuserregistrationpage.enterEmail(email);
		newuserregistrationpage.enterPassord(password);
		newuserregistrationpage.confirmPassord(password);
		boolean confirmReg = newuserregistrationpage.validateSuccessfullRegistration();
		Assert.assertTrue(confirmReg, fullName);
	}
}
