package Learning_TestNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import Generic_Utilities.File_Utility;
import objectRepository.LoginPage;

import objectRepository.WelcomePage;

public class LoginTest {
	@Test
	public void loginTest() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(File_Utility.getProperty("Url"));
		
		WelcomePage wp = new WelcomePage(driver);
		wp.getLoginLink().click();
		
		LoginPage lp = new LoginPage(driver);
		lp.getEmailTF().sendKeys(File_Utility.getProperty("email"));
		lp.getPasswordTF().sendKeys(File_Utility.getProperty("password"));
		lp.getLoginButton().click();
	}
}
