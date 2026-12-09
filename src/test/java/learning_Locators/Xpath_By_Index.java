package learning_Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_By_Index {
	public static void main(String[] args)  throws Exception{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//a[text()='Register']")).click();
		driver.findElement(By.xpath("(//input[@name='Gender'])[2]")).click();
		driver.findElement(By.xpath("(//input[@type='text'])[3]")).sendKeys("janani");
		driver.findElement(By.xpath("(//input[@type='text'])[4]")).sendKeys("eeswari");
		driver.findElement(By.xpath("(//input[@type='text'])[5]")).sendKeys("janani@gmail.com");
		driver.findElement(By.xpath("(//input[@class='text-box single-line password'])[1]")).sendKeys("janani@123");
		driver.findElement(By.xpath("(//input[@class='text-box single-line password'])[2]")).sendKeys("janani@123");
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//input[@type='submit'])[2]")).click();
	}
}
