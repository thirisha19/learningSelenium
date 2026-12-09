package Practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Popup_Task {
	
	public static void main(String[] args) throws Exception{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://selenium08.blogspot.com/2019/11/dropdown.html");
		Thread.sleep(2000);
		
		// step 1
		WebElement dropdownElement = driver.findElement(By.name("country"));
		
		// step 2
		Select selectCountry = new Select(dropdownElement);
		
		// fetch all the suggestion
		//List<WebElement> options = selectCountry.getOptions();
				
//		 print all suggestions
		//for(WebElement suggestion : options) { // iterate 12 times
			//System.out.println(suggestion.getText());
		//}
		
//      Select Even countries
		//for(int i=0; i<options.size();i++) {
		//	if(i%2==0) {
		//		WebElement name = options.get(i);
		//		System.out.println(name.getText());
		//	}
		
//		select odd countries
		//for(int i=0; i<options.size();i++) {
			//	if(i%2!=0) {
			//		WebElement name = options.get(i);
			//		System.out.println(name.getText());
			//	}
		
//		Select prime number countries
		//for(int i=0; i<options.size();i++) {
			//if(options.size()%i==0) {
				//WebElement name = options.get(i);
				//System.out.println(name.getText());
			//}
		
// select all countries by Index
		//for(int i=0;i<200;i++) {
			//System.out.println(selectCountry.getOptions().get(i).getText());
		//}
	}
}
