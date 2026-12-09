package Popups;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Hidden_Division_Popup {
	public static void main(String[] args) throws Exception{
		ChromeOptions options= new ChromeOptions();
		options.addArguments("--disable--notifications");
	 
		WebDriver driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.get("https://www.easemytrip.com/");
		Thread.sleep(2000);
	
		driver.findElement(By.xpath("//span[text()='Login or Signup']")).click();
		driver.findElement(By.id("shwlogn")).click();
		driver.findElement(By.id("txtEmail")).sendKeys("9876544508");
		driver.findElement(By.id("shwotp")).click();
	}
}
