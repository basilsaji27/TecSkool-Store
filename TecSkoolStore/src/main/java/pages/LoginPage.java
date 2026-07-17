package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	WebDriver driver;
	
	@FindBy(id = "login-email") WebElement loginEmailField;
	@FindBy(id = "login-password") WebElement loginPasswordField;
	@FindBy(id = "login-submit-button") WebElement loginBtn;
	@FindBy(id = "account-button")
	WebElement accountBtn;
	@FindBy(id = "account-text") WebElement userName;

	public LoginPage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public void clickingAccountOption() {
		accountBtn.click();
	}
	
	public void enteringLoginEmailCredential(String email) {
		loginEmailField.sendKeys(email);
	}
	
	public void enteringLoginPasswordCredential(String password) {
		loginEmailField.sendKeys(password);
	}
	
	public void clickingLoginBtn() {
		loginBtn.click();
	}
	
	public boolean validateSuccessfullRegistration() {
		return userName.isDisplayed();
	}
}
