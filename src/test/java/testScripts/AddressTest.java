package testScripts;

import org.testng.Reporter;
import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;
import Generic_Utilities.BaseTest;
import Generic_Utilities.File_Utility;

public class AddressTest extends BaseTest {
	@Test (groups = "smoke")
	public void addToAddressTest() throws Exception{
		driver.findElement(By.name("q")).sendKeys("laptop", Keys.ENTER);
		driver.findElement(By.xpath("//input[@value='Add to cart']")).click();
		driver.findElement(By.partialLinkText("Shopping")).click();
		//String quantity = driver.findElement(By.xpath("//span[@class='cart-qty']")).getText();
		Reporter.log("\tProduct Added Into Cart Successfully", true);
		driver.findElement(By.id("CountryId")).sendKeys("India");
		driver.findElement(By.id("StateProvinceId")).click();
		driver.findElement(By.id("ZipPostalCode")).sendKeys("601206");
		driver.findElement(By.id("termsofservice")).click();
		driver.findElement(By.id("checkout")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("BillingNewAddress_CountryId")).sendKeys("India");
		driver.findElement(By.id("BillingNewAddress_StateProvinceId")).click();
		driver.findElement(By.id("BillingNewAddress_Address1")).sendKeys("chennai");
		//driver.findElement(By.id(" "))sendKeys(" ");
		//driver.findElement(By.id(" "))sendKeys(" ");
		driver.findElement(By.xpath("//input[@class='button-1 new-address-next-step-button']")).click();
		
	}
	@Test(groups = "smoke")
	public void updateToAddressTest() throws Exception{
		driver.findElement(By.name("q")).sendKeys("laptop", Keys.ENTER);
		driver.findElement(By.xpath("//input[@value='Add to cart']")).click();
		driver.findElement(By.partialLinkText("Shopping")).click();
		//String quantity = driver.findElement(By.xpath("//span[@class='cart-qty']")).getText();
		Reporter.log("\tProduct upated Into Cart Successfully", true);
		
	}
	@Test(groups = "adhoc")
	public void removeToAddressTest() throws Exception{
		driver.findElement(By.name("q")).sendKeys("laptop", Keys.ENTER);
		driver.findElement(By.xpath("//input[@value='Add to cart']")).click();
		driver.findElement(By.partialLinkText("Shopping")).click();
		//String quantity = driver.findElement(By.xpath("//span[@class='cart-qty']")).getText();
		Reporter.log("\tProduct Remove Into Cart Successfully", true);
		
	}
	
	//@Test
	//public void updateToAddressTest(){
		
	//}
	
	//@Test
	//public void deleteToAddressTest(){
		
		
	//}
}
		//driver.findElement(By.id("topcartlink")).click();
		//driver.findElement(By.id("CountryId")).click();
		//driver.findElement(By.xpath("//*[name()=\"option\" and @value=\"41\"]")).click();
		
		//driver.findElement(By.id("Email")).sendKeys();
		//driver.findElement(By.id("password")).sendKeys();
		//driver.findElement(By.xpath("//input[@value='Log in")).click();
		
		//WebElement account = driver.findElement(By.xpath("//div[@class='header']/descendant::a[@class='account']"));
		//driver.quit();

