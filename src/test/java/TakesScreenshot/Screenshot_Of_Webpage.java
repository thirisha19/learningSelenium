package TakesScreenshot;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import java.io.File;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class Screenshot_Of_Webpage {
	public static void main(String[] args) throws Exception{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		Thread.sleep(2000);
		
		//Type cast a driver into a TakeScreenShot interface
		TakesScreenshot Ts = (TakesScreenshot) driver;
		
		//call the method and take the Screenshot
		File tempSS = Ts.getScreenshotAs(OutputType.FILE);
		
		//create a new File into main memory to save the Screenshot
		File mainSS = new File("./src/test/resources/screenshots/facebook.png");
		
		//copy the screen shot from temp memory to main memory
		FileHandler.copy(tempSS,mainSS);
		
		driver.quit();
	}
}
