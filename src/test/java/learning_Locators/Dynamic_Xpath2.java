//package learning_Locators;

//import org.openqa.selenium.By;
//import org.openqa.selenium.Keys;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;

//public class Dynamic_Xpath2 {
//	public static void main(String[] args) throws Exception{
//		WebDriver driver = new ChromeDriver();
//		driver.manage().window().minimize();
//		driver.get("https://www.amazon.in/");
//		Thread.sleep(2000);
		
//		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("laptop", Keys.ENTER);

//		WebElement name = driver.findElement(By.id("('productTitle')"))
//		WebElement name =driver.findElement(By.xpath("(//span[text()='Apple 2026 MacBook Air 15" Laptop with M5 chip: AI and Apple Intelligence, 38.91 cm (15.3") Liquid Retina Display, 16GB Unified Memory, 1TB SSD Storage, 12MP Center Stage Camera, Touch ID; Starlight'])[1]"));
//		System.out.println(name.getText());//
//		WebElement price = driver.findElement(By.xpath("(//span[text()='Apple 2026 MacBook Air 15" Laptop with M5 chip: AI and Apple Intelligence, 38.91 cm (15.3") Liquid Retina Display, 16GB Unified Memory, 1TB SSD Storage, 12MP Center Stage Camera, Touch ID; Starlight'])[1]/../../../..//span[@class='a-price-whole']"));//
//		System.out.println(price.getText());//
//		WebElement mrp = driver.findElement(By.xpath("(//span[text()='Apple 2026 MacBook Air 15" Laptop with M5 chip: AI and Apple Intelligence, 38.91 cm (15.3") Liquid Retina Display, 16GB Unified Memory, 1TB SSD Storage, 12MP Center Stage Camera, Touch ID; Starlight']) [1]/../../../..//div[@class='a-section aok-inline-block']"));
//		System.out.println(mrp.getText());//
//		WebElement discount = driver.findElement(By.xpath("((//span[text()='Apple 2026 MacBook Air 15" Laptop with M5 chip: AI and Apple Intelligence, 38.91 cm (15.3") Liquid Retina Display, 16GB Unified Memory, 1TB SSD Storage, 12MP Center Stage Camera, Touch ID; Starlight'])[1]/../../../..//div[@class='a-row']) [2]/span[3]"));
//		System.out.println(discount.getText());
//		WebElement delivery = driver.findElement(By.xpath("((//span[text()='Apple 2026 MacBook Air 15" Laptop with M5 chip: AI and Apple Intelligence, 38.91 cm (15.3") Liquid Retina Display, 16GB Unified Memory, 1TB SSD Storage, 12MP Center Stage Camera, Touch ID; Starlight']) [1]/../../../..//div[@class='a-column a-span12']) [1]"));
//		System.out.println(delivery.getText());
//		WebElement fastestDelivery = driver.findElement(By.xpath("((//span[text()='Apple 2026 MacBook Air 15" Laptop with M5 chip: AI and Apple Intelligence, 38.91 cm (15.3") Liquid Retina Display, 16GB Unified Memory, 1TB SSD Storage, 12MP Center Stage Camera, Touch ID; Starlight']) [1]/../../../..//div[@class='a-column a-span12']) [2]"));
//		System.out.println(fastestDelivery.getText());
//		driver.quit();
//	}
//}
