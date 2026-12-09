package Learning_TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import Generic_Utilities.File_Utility;


public class DDT_Practice2 {

	@DataProvider
	public String [][] searchData() {
		return File_Utility.getMultipleDataFromExcel("SearchData");
	}

	@Test(dataProvider = "searchData")
	public void searchTest(String product) throws InterruptedException {
		
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.flipkart.com/");
	Thread.sleep(2000);
	driver.findElement(By.xpath("//span[@class='b3wTlE']")).click();
	driver.findElement(By.name("q")).sendKeys (product, Keys. ENTER);
	Thread.sleep(2000);
	driver.quit();
	}
}
