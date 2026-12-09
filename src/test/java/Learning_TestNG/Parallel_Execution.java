package Learning_TestNG;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;


public class Parallel_Execution {
	@Test(invocationCount = 2, threadPoolSize=1)
	public void loginTest() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		
		driver.findElement(By.linkText("Log in")).click();
		driver.findElement(By.id("Email")).sendKeys("thiri@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("thiri123");
		
		driver.findElement(By.xpath("//input[@value='Log in']")).click();
		driver.quit();
	}
}
