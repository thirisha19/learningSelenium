package Learning_TestNG;

import java.io.FileInputStream;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Data_Driven_Testing_From_Excel_File{
	@Test
	public void registerTest() throws Exception{
		FileInputStream fis = new FileInputStream("./src/test/resources/testScript.Xlsx");
		Workbook book = WorkbookFactory.create(fis);
		Sheet sheet = book.getSheet("RegisterData");
		Row row =sheet.getRow(1);
		Cell cell =row.getCell(0);
		String Gender = cell.toString();
		//0r
		String FirstName = row.getCell(1).getStringCellValue();
		String LastName = row.getCell(2).getStringCellValue();
		String Email = row.getCell(3).getStringCellValue();
		String Password = row.getCell(4).getStringCellValue();
		String ConfirmPassword = row.getCell(5).getStringCellValue();
		
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		//driver.get(File_Utility.getProperty(""));
		driver.findElement(By.linkText("Register")).click();
		
		if(Gender.equals("Male")) {
			driver.findElement(By.id("gender-male")).click();
		}
		else if (Gender.equals("Female")){
			driver.findElement(By.id("gender-female")).click();
		}
		driver.findElement(By.id("FirstName")).sendKeys(FirstName);
		driver.findElement(By.id("LastName")).sendKeys(LastName);
		driver.findElement(By.id("Email")).sendKeys(Email);
		driver.findElement(By.id("Password")).sendKeys(Password);
		driver.findElement(By.id("ConfirmPassword")).sendKeys(ConfirmPassword);
		
		Thread.sleep(2000);
		driver.findElement(By.id("register-button")).click();
	}
}
