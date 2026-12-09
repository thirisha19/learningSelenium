package learning_Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class Id_Locator {
	public static void main(String[] args) throws Exception {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		Thread.sleep(2000);
		
		//Find the Location of Email Text Field -> Locator -> HTML
		By id =By.id("_R_1h6kqsqppb6amH1_");
		
		//Find the Email Text Field -> findElement() WebElement
		WebElement emailTF = driver.findElement(id);
		
		//Enter the Email
		emailTF.sendKeys("harishlovableboy@gmail.com");
		
		By id2 = By.id("_R_1hmkqsqppb6amH1_");
		WebElement passwordTF = driver.findElement(id2);
		passwordTF.sendKeys("harish@143");
		}
}