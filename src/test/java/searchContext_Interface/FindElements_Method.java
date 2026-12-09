package searchContext_Interface;

import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class FindElements_Method {
	
	public static void main(String[] args) throws Exception {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		
//		Find all the links present in welcome page
		List<WebElement>allLinks = driver.findElements(By.tagName("a"));
		
//		print no. of links
		System.out.println(allLinks.size());
		
//		iterate through  all the links
		for(int i=0;i<allLinks.size();i++) {
			
//		Getting 1 link as a webElement
			WebElement link = allLinks.get(i);
			
//		print the text of link
			System.out.println(link.getText());
		}
		
	System.out.println("------------------------------------");
	
	for(WebElement link : allLinks) {
		System.out.println(link.getText());
	}
	}
}
