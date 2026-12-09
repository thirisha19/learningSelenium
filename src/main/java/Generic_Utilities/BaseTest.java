package Generic_Utilities;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

public class BaseTest {
	
	public WebDriver driver;
	
	@Parameters("browser")
	@BeforeClass(alwaysRun =true)
	public void openBrowser(String browser) {
		if(browser.equals("chrome")){
			driver =new ChromeDriver();
		}
		else if(browser.equals("edge")){
			driver =new EdgeDriver();
		}
		//driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(File_Utility.getProperty("Url"));
		Reporter.log("\t\tBrowser Launched Successfully", true);
	}

	@BeforeMethod(alwaysRun = true)
	public void loginToDWS() {
		driver.findElement(By.linkText("Log in")).click();
		driver.findElement(By.id("Email")).sendKeys(File_Utility.getProperty("email"));
		driver.findElement(By.id("Password")).sendKeys(File_Utility.getProperty("password"));
		driver.findElement(By.xpath("//input[@value='Log in']")).click();
		Reporter.log("\t\tUser Logged In Successfully", true);
	}

	@AfterMethod(alwaysRun = true)
	public void logoutFromDWS() {
		driver.findElement(By.linkText("Log out")).click();
		Reporter.log("\t\tUser Logged Out Successfully", true);
	}

	@AfterClass(alwaysRun = true)
	public void closeBrowser() {
		driver.quit();
		Reporter.log("\t\tBrowser Closed Successfully", true);
	}
}

