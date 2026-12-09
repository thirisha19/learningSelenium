package learning_Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_Logical_Operator {
	public static void main(String[] args) throws Exception{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//input[@name='email' and @type='text']")).sendKeys("ram@gmail.com");
		driver.findElement(By.xpath("//input[@name='pass' and @type='password']")).sendKeys("ram@123");
		driver.findElement(By.xpath("//span[contains(@class,'x1lliihq ') and text()='Log in']")).click();
	}
}
