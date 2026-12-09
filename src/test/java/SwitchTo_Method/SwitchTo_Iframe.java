package SwitchTo_Method;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SwitchTo_Iframe {
	public static void main(String[] args) throws Exception{
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("https://zomato.com/india");

		driver.findElement(By.xpath("//button [text()='Log in']")).click();

		Thread.sleep(2000);

//		Switch to <iframe tag by index
//		driver.switchTo().frame(1);
		
//		Switch to <iframe tag by id or name
//		driver.switchTo().frame("auth-login-ui");

//		Switch to <iframe tag by WebElement
		WebElement loginFrame = driver.findElement(By.id("auth-login-ui"));
		driver.switchTo().frame(loginFrame);
		driver.findElement(By.xpath("//input[@type='number']")).sendKeys("1234567890");

//		Close Login Window
		driver.findElement(By.xpath("//*[name()='svg' and @class='sc-rbbb40-0 fJjczH']")).click();
		Thread.sleep(2000);
		driver.switchTo().defaultContent();
		driver.findElement(By.xpath("//button [text()='Sign up']")).click();
	}
}
