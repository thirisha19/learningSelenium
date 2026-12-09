package Learning_TestNG;

import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import com.aventstack.extentreports. ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter. ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import Generic_Utilities.File_Utility;


public class Learning_Extent_Report {
	@Test
	public void loginTest() {
//		Create a File to save/store the Report
		ExtentSparkReporter spark = new ExtentSparkReporter("./src/test/resources/reports/DWS_Login5.html");

//		Create a Report
		ExtentReports reports = new ExtentReports();

//		Modify Configure the Report (Optional)
		spark.config().setDocumentTitle("Demo Web Shop Report"); spark.config().setReportName("Demo Web Shop Login Report");
		spark.config().setTheme(Theme. DARK);
		
//	Attach the Report in HTML File
		reports.attachReporter (spark);
		
//		Start generating the Report for a Test Case 
		ExtentTest test = reports.createTest("loginTest");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		test.log(Status.INFO, "Welcome page displayed successfully...");


		test.log(Status. INFO, "Login page displayed successfully...");
		
		driver.findElement(By.linkText("Log in")).click();
		driver.findElement(By.id("Email")).sendKeys(File_Utility.getProperty("email"));
		driver.findElement(By.id("Password")).sendKeys(File_Utility.getProperty("password"));
		driver.findElement(By.xpath("//input[@value='Log in']")).click();
		test.log(Status. FAIL, "Error Message Displayed");
		driver.quit();

//		Save the Report
		reports.flush();
	}
	
}
