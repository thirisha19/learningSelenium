package learning_Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_Axes {
	public static void main(String[] args) throws Exception {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.gmail.com/");
		Thread.sleep(3000);
		
//		driver.findElement(By.xpath("//div[@class='O1Slxf']/descendant::span[text()='Next']/ancestor::div[@class='TNTaPb']/ancestor::div[@class='O1Slxf']/descendant::span[text()='Create account']")).click();
		driver.findElement(By.xpath("//div[@class='O1Slxf']/descendant::span[text()='Next']/ancestor::div[@class='TNTaPb']/ancestor::div[@class='O1Slxf']/descendant::span[text()='Create account']/ancestor::div[@class='n3Clv']/descendant::div[@jsname='U0exHf']")).click();
//		driver.finfElement(By.xpath(" "))
	}
}
