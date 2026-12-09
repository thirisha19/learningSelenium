package Actions_Class;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Scroll_Action {
	
	public static void main(String[] args) throws Exception{
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);

		WebElement addToCart = driver.findElement(By.xpath("(//input[@value='Add to cart'])[3]"));
		Actions action = new Actions(driver);
		action.scrollToElement(addToCart).perform();
		Thread.sleep(2000);

		
		WebElement facebook = driver.findElement(By.linkText("Facebook"));
		action.scrollToElement(facebook).perform();
		Thread.sleep(2000);

		action.click(facebook).perform();
	}
}
