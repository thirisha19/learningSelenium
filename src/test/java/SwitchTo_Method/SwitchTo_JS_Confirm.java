package SwitchTo_Method;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SwitchTo_JS_Confirm {
	public static void main(String[] args) throws Exception {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		
		driver.findElement(By.linkText("Log in")).click();
		driver.findElement(By.id("Email")).sendKeys("nikhil26@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("nikhil123");
		driver.findElement(By.xpath("//input[@value='Log in']")).click();
		driver.findElement(By.linkText("nikhil26@gmail.com")).click();
		
		driver.findElement(By.linkText("Addresses")).click();
		Thread.sleep(2000);

		//Alert appears
		driver.findElement(By.xpath("//input[@value='Delete']")).click();
		Thread.sleep(2000);

		
//		Handle the alert
		System.out.println(driver.switchTo().alert().getText());
//		driver.switchTo().alert().dismiss();
		driver.switchTo().alert().accept();
	}
}
