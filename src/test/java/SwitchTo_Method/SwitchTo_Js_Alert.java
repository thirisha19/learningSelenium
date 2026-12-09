package SwitchTo_Method;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class SwitchTo_Js_Alert {
	public static void main(String[] args) throws Exception {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		
//		Alert appear's
		driver.findElement(By.xpath("//input[@value='Search']")).click();
		
//		Handle the Exception
		Thread.sleep(2000);
		System.out.println(driver.switchTo().alert().getText());
		driver.switchTo().alert().accept();
		
//		Action perform after Handling the Exception
		driver.findElement(By.xpath("//span[@class='cart-label']")).click();
		driver.quit();
	}
}
