package Practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class List_WebElement_By_name_prize {
	public static void main(String[] args) throws Exception {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//span[@class='b3wTlE']")).click();
		driver.findElement(By.name("q")).sendKeys("mobile");
		Thread.sleep(2000);
		
		List<WebElement> suggestions = driver.findElements(By.xpath("//div[class='dKRkjn']"));
		for (WebElement suggestion : suggestions)
			if(suggestion.getText().equals("mobile under 20000rs")){
				suggestion.click();
				break; // to fail the condition
			}
		
	}
//	class="RG5Slk"
}
