package Actions_Class;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Click_Action {
	
	public static void main(String[] args) throws Exception {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		
//		Find the webElement, on which you want to perform Mouse Action
		WebElement element = driver.findElement(By.linkText("Register"));
		
//		Create an Object of Actions class, by passing driver in constructor
		Actions actions = new Actions(driver);
		
//		Call the method and perform the action
		actions.click(element).perform();
	}
}
