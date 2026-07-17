package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.PageUtility;
import utilities.WaitUtility;

public class NewUserRegistrationPage {

	@FindBy(id = "account-button")
	WebElement accountBtn;
	@FindBy(id = "show-register-link")
	WebElement registerHere;
	@FindBy(id = "register-name")
	WebElement fullNameField;
	@FindBy(id = "register-email")
	WebElement emailField;
	@FindBy(id = "register-password")
	WebElement passwordField;
	@FindBy(id = "register-confirm-password")
	WebElement confirmPasswordField;
	@FindBy(id = "account-text") WebElement userName;

	public NewUserRegistrationPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	WebDriver driver;
	WaitUtility waitutility = new WaitUtility();
	PageUtility pageutility = new PageUtility();

	public void clickAccountsBtn() {
		accountBtn.click();

	}

	public void clickRegisterHereButton() {
		// waitutility.waitForElement(driver, registerHere);
		//pageutility.scrollIntoView(driver, registerHere);
		// pageutility.jsClick(driver, registerHere);
		registerHere.click();
	}

	public void enterFullName(String fullName) {
		fullNameField.sendKeys(fullName);
	}

	public void enterEmail(String emailId) {
		emailField.sendKeys(emailId);
	}

	public void enterPassord(String password) {
		passwordField.sendKeys(password);
	}

	public void confirmPassord(String password) {
		confirmPasswordField.sendKeys(password);
	}
	
	public boolean validateSuccessfullRegistration() {
		return userName.isDisplayed();
	}
}
