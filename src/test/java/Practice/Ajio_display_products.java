package Practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Ajio_display_products {
	public static void main(String[] args) throws InterruptedException  {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		//driver.get("https://www.flipkart.com/");
		//Thread.sleep(2000);
		
		//driver.findElement(By.xpath("//span[@class='b3wTlE']")).click();
		
		//driver.findElement(By.name("q")).sendKeys("jeans",Keys.ENTER);
		
		
		

		        // Open Website
		        driver.get("https://demowebshop.tricentis.com/");

		        // Click Apparel & Shoes
		        driver.findElement(By.linkText("Apparel & Shoes")).click();

		        // Get all displayed product prices
		        List<WebElement> prices = driver.findElements(By.xpath("//span[@class='price actual-price']"));

		        System.out.println("Displayed Product Prices:");

		        boolean allGreaterThan500 = true;

		        for (WebElement price : prices) {

		            // Print Original Price
		            String priceText = price.getText();
		            System.out.println(priceText);

		            // Remove Currency Symbol and Comma
		            priceText = priceText.replace("$", "")
		                                 .replace("₹", "")
		                                 .replace(",", "")
		                                 .trim();

		            double productPrice = Double.parseDouble(priceText);

		            // Validation
		            if (productPrice <= 500) {
		                allGreaterThan500 = false;
		                System.out.println("Product price is NOT greater than 500 : " + productPrice);
		            }
		        }

		        // Final Result
		        if (allGreaterThan500) {
		            System.out.println("\nPASS : All displayed product prices are greater than ₹500.");
		        } else {
		            System.out.println("\nFAIL : Some product prices are less than or equal to ₹500.");
		        }

		        driver.quit();
	
	}
}
