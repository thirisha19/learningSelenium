package Learning_TestNG;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import Generic_Utilities.File_Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Hard_Assert {
	@Test
	public void loginTest(){
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(File_Utility.getProperty("url"));
		
		Assert.assertEquals(driver.getTitle(), "Demo Web Shop", "Welcome page not found");
		driver.findElement(By.linkText("Log in")).click();
		
		Assert.assertEquals(driver.getCurrentUrl().contains("login"), true, "Login page not found");
		driver.findElement(By.id("Email")).sendKeys();
		driver.findElement(By.id("password")).sendKeys();
		driver.findElement(By.xpath("//input[@value='Log in")).click();
		
		WebElement account = driver.findElement(By.xpath("//div[@class='header']/descendant::a[@class='account']"));
		Assert.assertEquals(account.getText(), File_Utility.getProperty("email"),"Login Failed");
		driver.quit();
	}
}
