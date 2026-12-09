package Learning_TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import Generic_Utilities.File_Utility;

public class DDT_Practice {
	@Test
	public void registerTest() throws InterruptedException{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.linkText("Register")).click();
		
		if(File_Utility.getSingleDataFromExcel("RegisterData", 2, 0).equals("Male")) {
			driver.findElement(By.id("gender-male")).click();
		}else if(File_Utility.getSingleDataFromExcel("RegisterData", 2, 0).equals("Female")) {
			driver.findElement(By.id("gender-Female")).click();
		}
		driver.findElement(By.id("FirstName")).sendKeys(File_Utility.getSingleDataFromExcel("RegisterData", 2, 1));
		driver.findElement(By.id("LastName")).sendKeys(File_Utility.getSingleDataFromExcel("RegisterData", 2, 2));
		driver.findElement(By.id("Email")).sendKeys(File_Utility.getSingleDataFromExcel("RegisterData", 2, 3));
		driver.findElement(By.id("Password")).sendKeys(File_Utility.getSingleDataFromExcel("RegisterData", 2, 4));
		driver.findElement(By.id("ConfirmPassword")).sendKeys(File_Utility.getSingleDataFromExcel("RegisterData", 2, 5));
		Thread.sleep(2000);
		driver.findElement(By.id("register-button")).click();
	}
}