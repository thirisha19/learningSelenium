package testScripts;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import Generic_Utilities.BaseTest;
public class PurchaseTest extends BaseTest {
	@Test(priority = 1 , groups = "system")
	public void purchaseProductViaCOD() {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	        // Step 1: Search and add product
	        driver.findElement(By.name("q")).sendKeys("laptop", Keys.ENTER);
	        driver.findElement(By.xpath("//input[@value='Add to cart']")).click();

	        // Step 2: Go to Shopping Cart
	        driver.findElement(By.partialLinkText("Shopping cart")).click();
	        driver.findElement(By.name("termsofservice")).click(); // accept terms
	        driver.findElement(By.id("checkout")).click();

	        // Step 3: Billing Address (continue)
	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@title='Continue']"))).click();

	        // Step 4: Shipping Method
	        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("input.shipping-method-next-step-button"))).click();

	        // Step 5: Payment Method (Cash on Delivery)
	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@value='Payments.CashOnDelivery']"))).click();
	        driver.findElement(By.cssSelector("input.payment-method-next-step-button")).click();

	        // Step 6: Payment Information (continue)
	        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("input.payment-info-next-step-button"))).click();

	        // Step 7: Confirm Order
	        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("input.confirm-order-next-step-button"))).click();

	        // Verify success message
	        WebElement successMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.title strong")));
	        Assert.assertEquals(successMsg.getText(), "Your order has been successfully processed!", "Order Failed");

	        Reporter.log("\tProduct Purchased Successfully via COD", true);
	    }

	    @Test(priority = 2 , groups = "integration")
	    public void purchaseProductViaCC() {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	        // Step 1: Search and add product
	        driver.findElement(By.name("q")).sendKeys("laptop", Keys.ENTER);
	        driver.findElement(By.xpath("//input[@value='Add to cart']")).click();

	        // Step 2: Go to Shopping Cart
	        driver.findElement(By.partialLinkText("Shopping cart")).click();
	        driver.findElement(By.name("termsofservice")).click();
	        driver.findElement(By.id("checkout")).click();

	        // Step 3: Billing Address
	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@title='Continue']"))).click();

	        // Step 4: Shipping Method
	        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("input.shipping-method-next-step-button"))).click();

	        // Step 5: Payment Method (Credit Card)
	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@value='Payments.CreditCard']"))).click();
	        driver.findElement(By.cssSelector("input.payment-method-next-step-button")).click();

	        // Step 6: Payment Information (fill card details)
	        driver.findElement(By.id("CardholderName")).sendKeys("Test User");
	        driver.findElement(By.id("CardNumber")).sendKeys("4111111111111111"); // test Visa number
	        driver.findElement(By.id("ExpireMonth")).sendKeys("12");
	        driver.findElement(By.id("ExpireYear")).sendKeys("2030");
	        driver.findElement(By.id("CardCode")).sendKeys("123");
	        driver.findElement(By.cssSelector("input.payment-info-next-step-button")).click();

	        // Step 7: Confirm Order
	        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("input.confirm-order-next-step-button"))).click();

	        // Verify success message
	        WebElement successMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.title strong")));
	        Assert.assertEquals(successMsg.getText(), "Your order has been successfully processed!", "Order Failed");

	        Reporter.log("\tProduct Purchased Successfully via Credit Card", true);
	    }
}
