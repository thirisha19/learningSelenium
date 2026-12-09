package TakesScreenshot;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class screenshot_Of_WebElement {
	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//span[@class='b3wTlE']")).click();
		
//		find the WebElement, of which want to take the screenshot
		WebElement logo = driver.findElement(By.xpath("//div[contains(@class,'_7dzyg2w')]"));
		
//		call the method and take the screenshot	
		File source = logo.getScreenshotAs(OutputType.FILE);
		
//		create a new file into main memory to save the Screenshot
		File destination = new File("./src/test/resources/screenshots/WEflipkart.jpeg");
		
//		copy the screenshot from  source to destination Or temp memory to main memory
		FileHandler.copy(source,destination);
		
		driver.quit();
		
	}
}
