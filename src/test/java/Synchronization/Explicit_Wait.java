package Synchronization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Explicit_Wait {

		public static void main(String[] args) { 
		System.setProperty("webdriver.edge.driver", "./drivers/msedgedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		WebDriverWait Wait = new WebDriverWait(driver,Duration.ofSeconds(30));
		Wait.until(ExpectedConditions.textToBe(By.xpath("//a[@class='ico-register']"), "Register"));
		driver.findElement(By.xpath("//a[@class='ico-register']")).click();

		driver.findElement(By.id("gender-female")).click();

		Wait.until(ExpectedConditions.elementToBeSelected(By.id("gender-female")));

		driver.findElement(By.name("FirstName")).sendKeys("Dhivya");

		Wait.until(ExpectedConditions.attributeContains(By.name("FirstName"), "value", "Dhivya"));

		Wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("LastName")));
		driver.findElement(By.name("LastName")).sendKeys("dharshini");

		Wait.until(ExpectedConditions.presenceOfElementLocated(By.id("Email")));

		driver.findElement(By.id("Email")).sendKeys("dhivya@gmail.com");

		Wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("Password")));
		driver.findElement(By.id("Password")).sendKeys("dhivya123");

		Wait.until(ExpectedConditions.presenceOfElementLocated(By.id("ConfirmPassword")));

		driver.findElement(By.id("ConfirmPassword")).sendKeys("dhivya123");

		Wait.until(ExpectedConditions.elementToBeClickable(By.id("register-button")));

		driver.findElement(By.id("register-button")).click();
	}
}
