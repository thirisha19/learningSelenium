package searchContext_Interface;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Flipkart {
	public static void main(String[] args) throws Exception {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//span[@class='b3wTlE']")).click();
		driver.findElement(By.name("q")).sendKeys("mobiles", Keys.ENTER);
		driver.findElement(By.xpath("(//div[@class='RG5Slk']) [1]")).click();

//	Even a new tab/window has opened, but still our control is present in old tab.

//	So, before performing the action on newly opened window, 1st we have to switch the driver control
//	to new window/tab

		Thread.sleep(1000);

		String currentWindowHandle = driver.getWindowHandle();

		Set<String> allWindowHandles = driver.getWindowHandles(); //2 handle's

		allWindowHandles.remove(currentWindowHandle);

		for (String windowHandle : allWindowHandles) {
			driver.switchTo().window(windowHandle);
			System.out.println(driver.getTitle());
			Thread.sleep(2000);
			driver.findElement(By.xpath("//div[text()= 'Buy now']/../../../../../../../../../../descendant::*[name()='svg']")).click();
			driver.findElement(By.xpath("//span[text()='Cart']")).click();
		}

	}
}
