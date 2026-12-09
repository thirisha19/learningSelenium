package Learning_TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import Generic_Utilities.File_Utility;

public class Learning_Soft_Assert {
	@Test
	public void loginTest(){
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(File_Utility.getProperty("url"));
		
		SoftAssert ast = new SoftAssert();
		ast.assertEquals(driver.getTitle(), "Demo Web Shop", "Welcome page not found");
		driver.findElement(By.linkText("Log in")).click();
		
		ast.assertEquals(driver.getCurrentUrl().contains("login"), true, "Login page not found");
		driver.findElement(By.id("Email")).sendKeys();
		driver.findElement(By.id("password")).sendKeys();
		driver.findElement(By.xpath("//input[@value='Log in")).click();
		
		WebElement account = driver.findElement(By.xpath("//div[@class='header']/descendant::a[@class='account']"));
		ast.assertEquals(account.getText(), File_Utility.getProperty("email"),"Login Failed");
		driver.quit();
	}
}
