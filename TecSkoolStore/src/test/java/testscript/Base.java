package testscript;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import utilities.LoggerHelper;

public class Base {
	
	WebDriver driver;
	private static final Logger log = LoggerHelper.getLogger(Base.class);
	
	@BeforeMethod
	public void browserinitialization() {
		log.info("Launching Chrome Browser!...................!!");
		driver = new ChromeDriver();
		driver.get("https://testcart.tecskool.com/");
		driver.manage().window().maximize();
		log.info("Browser launched successfully.");
	}
	
	@AfterMethod
	public void tearDown() {
		log.info("Closing browser...");
		driver.quit();
	}
}
