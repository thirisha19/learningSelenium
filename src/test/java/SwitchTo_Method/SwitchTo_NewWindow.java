package SwitchTo_Method;

import java.util.Set;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class SwitchTo_NewWindow {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver(); driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(2000);
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		System.out.println("--------------------------------------");

//	Open Amazon in a new tab

	driver.switchTo().newWindow(WindowType.TAB);
	driver.get("https://www.amazon.in/");
	Thread.sleep(2000);
	System.out.println(driver.getTitle());
	System.out.println(driver.getCurrentUrl());
	System.out.println("------------------------------------------");

//	Open myntra in new window

	driver.switchTo().newWindow(WindowType.WINDOW); driver.get("https://www.myntra.com");
	Thread.sleep(2008);
	System.out.println(driver.getTitle());
	System.out.println(driver.getCurrentUrl());
	System.out.println("--------------------------------------------");

//	It will close myntra window
//	driver.close();

//	It will close all the tab's or window's
//	driver.quit();

//	Want to switch to amazon window

	String currentID = driver.getWindowHandle();   //current window handle i.e. Myntra

	Set<String> allIDs = driver.getWindowHandles();    //Flipkart, Amazon, Myntra

	allIDs.remove(currentID);   //Amazon, Flipkart

	for (String id: allIDs) {
		driver.switchTo().window(id);
		if (driver.getTitle().contains("Amazon.in")) {
			break;
		}
	}


	System.out.println(driver.getTitle());
	System.out.println(driver.getCurrentUrl());
	driver.close();  //amazon window will close

//	Go to flipkart window

	for (String id: allIDs) {
		driver.switchTo().window(id);
		if (driver.getCurrentUrl().contains("flipkart.com")) {
			break;
		}
	}
	System.out.println("-----------------------------");
	System.out.println(driver.getTitle());
	System.out.println(driver.getCurrentUrl()); 

	driver.close();

//	Go to Myntra window

	driver.switchTo().window(currentID);
	System.out.println("------------------------------");
	System.out.println(driver.getTitle());
	System.out.println(driver.getCurrentUrl());
	driver.quit();
}
}
