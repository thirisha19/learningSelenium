package testScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;
import Generic_Utilities.BaseTest;
import Generic_Utilities.File_Utility;

public class CartTest extends BaseTest {
	@Test(priority = 1 , groups = "smoke")
	public void addToCartTest()  {
		driver.findElement(By.name("q")).sendKeys("laptop", Keys.ENTER);
		driver.findElement(By.xpath("//input[@value='Add to cart']")).click();
		driver.findElement(By.partialLinkText("Shopping")).click();
		String quantity = driver.findElement(By.xpath("//span[@class='cart-qty']")).getText();
		String quantityNumber = quantity.replace("(", "").replace(")", "");
		Assert.assertEquals(Integer.parseInt(quantityNumber) > 0, true, "Product Not Added To Cart");
		Reporter.log("\tProduct Added Into Cart Successfully", true);
	}

	@Test(priority = 2 , groups = {"smoke","functional"})

	public void updateProductCountTest() {
		driver.findElement(By.partialLinkText("Shopping")).click();
		WebElement quantity = driver.findElement(By.xpath("//input[contains(@name, 'itemquantity')]"));
		quantity.clear();
		quantity.sendKeys("5");
		Assert.assertEquals(quantity.getAttribute("value"), "5", "Product Count Mismatch");
		driver.findElement(By.name("updatecart")).click();
		Reporter.log("\tProduct Count Updated Successfully", true);
	}
	
	@Test(priority = 3 , groups = "adhoc")

	public void removeFromCartTest() {
		driver.findElement(By.partialLinkText("Shopping")).click();
		driver.findElement(By.name("removefromcart")).click();
		driver.findElement(By.name("updatecart")).click();
		String quantity = driver.findElement(By.xpath("//span[@class='cart-qty']")).getText();
		String quantityNumber = quantity.replace("(", "").replace(")", "");
		Assert.assertEquals(Integer.parseInt(quantityNumber) == 0 ,  true, "Product Not Removed From Cart");
		Reporter.log("\tProduct Removed From Cart Successfully", true);

	}
}
