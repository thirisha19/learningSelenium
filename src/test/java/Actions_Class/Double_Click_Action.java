package Actions_Class;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Double_Click_Action {
	
	public static void main(String[] args) throws Exception{
		
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);

		WebElement element = driver.findElement(By.xpath("//strong[text()='Newsletter']"));
		Actions action = new Actions(driver);
		action.doubleClick(element).perform();
		Thread.sleep(2000);

		WebElement element2 = driver.findElement(By.xpath("//span[text()='Sign up for our newsletter:']"));
		action.doubleClick(element2).click().perform();
	}
}
