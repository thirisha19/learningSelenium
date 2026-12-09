package testScripts;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import Generic_Utilities.BaseTest;
public class WishlistTest extends BaseTest {
	@Test(priority = 1 , groups = { "functional","smoke"})
		public void addToWishlistTest() {
	        driver.findElement(By.name("q")).sendKeys("laptop", Keys.ENTER);

	        // Correct locator for wishlist button
	        driver.findElement(By.cssSelector("input.add-to-wishlist-button")).click();

	        driver.findElement(By.partialLinkText("Wishlist")).click();

	        String qty = driver.findElement(By.xpath("//span[@class='wishlist-qty']")).getText();
	        String qtyNumber = qty.replace("(", "").replace(")", "");
	        Assert.assertTrue(Integer.parseInt(qtyNumber) > 0, "Product not added to Wishlist");

	        Reporter.log("\tProduct Added Into Wishlist Successfully", true);
	    }

	    @Test(priority = 2 ,groups = "smoke")
	    public void updateProductCountTest() {
	        driver.findElement(By.partialLinkText("Wishlist")).click();

	        // Locate quantity input inside wishlist table
	        WebElement quantity = driver.findElement(By.xpath("//table[@class='cart']//input[contains(@name,'itemquantity')]"));
	        quantity.clear();
	        quantity.sendKeys("2");

	        // Wishlist update button
	        driver.findElement(By.name("updatewishlist")).click();

	        Assert.assertEquals(quantity.getAttribute("value"), "2", "Wishlist Product Count Mismatch");

	        Reporter.log("\tWishlist Product Count Updated Successfully", true);
	    }

	    @Test(priority = 3 , groups = "system")
	    public void removeFromWishlistTest() {
	        driver.findElement(By.partialLinkText("Wishlist")).click();

	        // Remove checkbox inside wishlist table
	        List<WebElement> removeCheckboxes = driver.findElements(By.name("removefromwishlist"));
	        for (WebElement checkbox : removeCheckboxes) {
	            if (!checkbox.isSelected()) {
	                checkbox.click();
	            }
	        }

	        driver.findElement(By.name("updatewishlist")).click();

	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        wait.until(ExpectedConditions.textToBe(By.xpath("//span[@class='wishlist-qty']"), "(0)"));

	        String qty = driver.findElement(By.xpath("//span[@class='wishlist-qty']")).getText();
	        String qtyNumber = qty.replace("(", "").replace(")", "");
	        Assert.assertEquals(Integer.parseInt(qtyNumber), 0, "Product not removed from Wishlist");

	        Reporter.log("\tProduct Removed From Wishlist Successfully", true);
	    }

	    @Test(priority = 4 , groups = "adhoc")
	    public void addToCartFromWishlistTest() {
	        driver.findElement(By.partialLinkText("Wishlist")).click();

	        // Add to cart checkbox inside wishlist table
	        WebElement addToCartCheckbox = driver.findElement(By.xpath("//table[@class='cart']//input[@name='addtocart']"));
	        if (!addToCartCheckbox.isSelected()) {
	            addToCartCheckbox.click();
	        }

	        driver.findElement(By.name("addtocartbutton")).click();

	        driver.findElement(By.partialLinkText("Shopping cart")).click();
	        String qty = driver.findElement(By.xpath("//span[@class='cart-qty']")).getText();
	        String qtyNumber = qty.replace("(", "").replace(")", "");
	        Assert.assertTrue(Integer.parseInt(qtyNumber) > 0, "Product not added to Cart from Wishlist");

	        Reporter.log("\tProduct Added To Cart From Wishlist Successfully", true);
	}
}
