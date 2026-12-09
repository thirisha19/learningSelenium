package Popups;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class File_Upload_Popup {
	public static void main(String[] args) throws Exception {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://the-internet.herokuapp.com/upload");
		Thread.sleep(2000);
		
// 		Find choose file WebElement
		WebElement element = driver.findElement(By.id("file-upload"));
		Thread.sleep(2000);
		
//		Call sendkeys(), by passing the path of file -. InvalidArgumentException
		element.sendKeys("C:\\Users\\HP\\Documents\\Thirisha\\grammer\\articles.txt");
		
		driver.findElement(By.id("file-submit")).click();
	}
}
