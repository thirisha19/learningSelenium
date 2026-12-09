package Actions_Class;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Drag_And_Drop_Action {

	public static void main(String[] args) throws Exception{
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/HP/Downloads/DragandDrop.html");
		Thread.sleep(2000);
		
//		correct way
		Actions action = new Actions(driver);
		for(int i=1;i<7;i++) {
			WebElement dragElement = driver.findElement(By.id("cap-"+ i));
			WebElement dropElement = driver.findElement(By.id("cc-"+ i));
			action.dragAndDrop(dragElement, dropElement).perform();

		//WebElement dragElement = driver.findElement(By.id("cap-1"));
		//WebElement dropElement = driver.findElement(By.id("cc-1"));
		//Actions action = new Actions(driver);
		//action.dragAndDrop(dragElement, dropElement).perform();
		//Thread.sleep(2000);
		
		//WebElement dragElement1 = driver.findElement(By.id("cap-2"));
		//WebElement dropElement1 = driver.findElement(By.id("cc-2"));
		//Actions action1 = new Actions(driver);
		//action1.dragAndDrop(dragElement1, dropElement1).perform();
		//Thread.sleep(2000);
		
		//WebElement dragElement2 = driver.findElement(By.id("cap-3"));
		//WebElement dropElement2 = driver.findElement(By.id("cc-3"));
		//Actions action2 = new Actions(driver);
		//action2.dragAndDrop(dragElement2, dropElement2).perform();
		
		//WebElement dragElement3 = driver.findElement(By.id("cap-4"));
		//WebElement dropElement3 = driver.findElement(By.id("cc-4"));
		//Actions action3 = new Actions(driver);
		//action3.dragAndDrop(dragElement3, dropElement3).perform();
		
		//WebElement dragElement4 = driver.findElement(By.id("cap-5"));
		//WebElement dropElement4 = driver.findElement(By.id("cc-5"));
		//Actions action4 = new Actions(driver);
		//action4.dragAndDrop(dragElement4, dropElement4).perform();
		
		//WebElement dragElement5 = driver.findElement(By.id("cap-6"));
		//WebElement dropElement5 = driver.findElement(By.id("cc-6"));
		//Actions action5 = new Actions(driver);
		//action5.dragAndDrop(dragElement5, dropElement5).perform();
		
		}
	}
}
