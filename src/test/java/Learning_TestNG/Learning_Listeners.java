package Learning_TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations. Listeners;
import org.testng.annotations.Test;

import Generic_Utilities.File_Utility;

@Listeners(Learning_TestNG.ListenerImplemention.class)
public class Learning_Listeners {

	public static WebDriver driver;

	@Test

	public void loginTest() throws Exception {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(File_Utility.getProperty("url"));
		Assert.assertEquals(driver.getTitle(), "Demo Web Shop");
		driver.findElement(By.linkText("Log in")).click();
		Assert.assertEquals(driver.getCurrentUrl().contains("register"), true);
		driver.findElement(By.id("Email")).sendKeys(File_Utility.getProperty("email"));
		driver.findElement(By.id("Password")).sendKeys(File_Utility.getProperty("password"));
		driver.findElement(By.xpath("//input[@value='Log in']")).click();
		WebElement logout = driver.findElement(By.linkText("Log out"));
		Assert.assertEquals(logout.isDisplayed(), true);
		Reporter.log("PASS -> User Logged In Successfully...");
		driver.quit();
	}
}
