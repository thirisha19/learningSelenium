package Learning_TestNG;

import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
public class Learning_Data_Provider {
	@DataProvider
	public String[][] loginDataProvider(){
//		Create a 2D array of string/Object type
		String[][] data = new String[5][2];
		
//		store the data by using index
		data[0][0]="thiri345@gmail.com";
		data[0][1]="thirih652";
		
		data[0][0]="thiri45@gmail.com";
		data[0][1]="thih652";
		
		data[0][0]="thiri3567@gmail.com";
		data[0][1]="thieh65";
		
		data[0][0]="thiri35@gmail.com";
		data[0][1]="thieh52";
		
		data[0][0]="thiri387@gmail.com";
		data[0][1]="thieh62";
		
		return data;
	}
	@Test(dataProvider = "loginDataProvider")
	public void logintest(String email,String password) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		
		driver.findElement(By.linkText("Log in")).click();
		driver.findElement(By.id("Email")).sendKeys(email);
		driver.findElement(By.id("Password")).sendKeys(password);
		
		driver.findElement(By.xpath("//input[@value='Log in']")).click();
		driver.quit();
	}
}
