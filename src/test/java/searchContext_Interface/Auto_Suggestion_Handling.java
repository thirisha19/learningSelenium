package searchContext_Interface;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Auto_Suggestion_Handling {
	public static void main(String[] args) throws Exception{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");
		driver.findElement(By.id("APjFqb")).sendKeys("chennai");
		Thread.sleep(2000);
		
		// fetch all the suggestion
		List<WebElement> suggestions = driver.findElements(By.xpath("//div[@class='wM6W7d']"));
		
		// print all suggestions
		for(WebElement suggestion : suggestions) { // iterate 12 times
			System.out.println(suggestion.getText());
		}
		
		// 1) click on particular suggestion
//		suggestions.get(7).click();
		
		// 2) click on random suggestion
		// Random random = new Random(); // object
//		 int index = random.nextInt(); // it generate random int number
//		 int index = random.nextInt(10); // it generate  from start of int number till 10
//		int index = random.nextInt(0,9); // it generate the number  between 0 to 9
//		suggestions.get(index).click();
		
//		3) click on " chennai super kings" suggestion
		for (WebElement suggestion : suggestions)
		if(suggestion.getText().equals("chennai super kings")){
			suggestion.click();
			break; // to fail the condition
		}
	}
}
