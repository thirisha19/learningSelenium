package learning_Locators;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class practice_Locator {
	public static void main(String[] args) throws InterruptedException{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.shoppersstack.com/signup");
		Thread.sleep(2000);
		
        By id1 =By.id("first Name");
		
		//Find the Email Text Field -> findElement() WebElement
		WebElement first = driver.findElement(id1);
		
		//Enter the Email
		first.sendKeys("divya");
		
//		driver.findElement(By.cssSelector("[for=\'First Name\']")).sendKeys("thirisha");
//		driver.findElement(By.cssSelector("[ /html/body/div[4]/div[1]/div[1]/div[3]/form/input[1]]")).sendKeys("");
	}
}