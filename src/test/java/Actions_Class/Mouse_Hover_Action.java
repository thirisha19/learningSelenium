package Actions_Class;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Mouse_Hover_Action {
	
	public static void main(String[] args) throws Exception{
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		Thread.sleep(2000);

		WebElement fresh = driver.findElement(By.xpath("//span[text()='Fresh']"));
		Actions action = new Actions(driver);
		action.moveToElement(fresh).perform();
		Thread.sleep(2000);

		WebElement shop = driver.findElement(By.linkText("Shop all groceries on Amazon"));
		action.moveToElement(shop).perform();
		Thread.sleep(2000);

		action.click().perform();
	}
}
