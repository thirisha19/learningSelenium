package Learning_TestNG;

import java.io.FileInputStream;
import java.util.Properties;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Data_Driven_Testing_From_Properties_File {
	@Test
	public void loginTest() throws Exception{
		
//		create a java Representation object of external file
		FileInputStream fis = new FileInputStream ("./src/main/resources/CommonData.Properties");
		
//		Create an Object of Properties class
		Properties property = new Properties();
		
//		Load the file into Properties Object
		property.load(fis);
		
//		call the method and fetch the data
		String url = property.getProperty("Url");
		String email = property.getProperty("email");
		String password = property.getProperty("password");
		
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(url);
		
		driver.findElement(By.linkText("Log in")).click();
		driver.findElement(By.id("Email")).sendKeys(email);
		driver.findElement(By.id("Password")).sendKeys(password);
		
		driver.findElement(By.xpath("//input[@value='Log in']")).click();
		driver.quit();
	}
}



