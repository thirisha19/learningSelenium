package SwitchTo_Method;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SwitchTo_JS_prompt {
	public static void main(String[] args) throws Exception{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		Thread.sleep(2000);

//		Alert appears
		driver.findElement(By.xpath("//button [text()='Click for JS Prompt']")).click();
		Thread.sleep(2000);

		//Fetch the text
		System.out.println(driver.switchTo().alert().getText());

		//Enter the data
		driver.switchTo().alert().sendKeys("1234567890");

//		Handle the alert
		driver.switchTo().alert().accept();
		driver.switchTo().alert(); //NoAlertPresentException
	}
}
