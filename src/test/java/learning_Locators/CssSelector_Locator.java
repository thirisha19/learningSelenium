package learning_Locators;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class CssSelector_Locator {
	public static void main(String[] args) throws InterruptedException{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.irctc.co.in/nget/train-search");
		Thread.sleep(2000);
		
		driver.findElement(By.cssSelector("[aria-label=\'Enter From station. Input is Mandatory.\' ]")).sendKeys("chennai");
		driver.findElement(By.cssSelector("[aria-label=\'Enter To station. Input is Mandatory.\' ]")).sendKeys("chrompet");
	}
}
