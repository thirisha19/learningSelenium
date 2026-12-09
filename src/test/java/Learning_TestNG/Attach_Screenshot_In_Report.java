package Learning_TestNG;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import Generic_Utilities.File_Utility;
import objectRepository.LoginPage;
import objectRepository.WelcomePage;

public class Attach_Screenshot_In_Report {
	@Test
	public void loginTest() {
		ExtentSparkReporter spark = new ExtentSparkReporter("./src/test/resources/reports/DWS_Report_SS3.html");
	    ExtentReports report = new ExtentReports();
	    report.attachReporter(spark);
	    ExtentTest test = report.createTest("loginTest");

	    WebDriver driver = new ChromeDriver();

	    TakesScreenshot ts = (TakesScreenshot) driver;

	    driver.manage().window().maximize();
	    driver.get(File_Utility.getProperty("Url"));
	    test.log(Status.INFO, "welcome page displayed...");
	    test.addScreenCaptureFromBase64String(ts.getScreenshotAs(OutputType.BASE64), "Welcome Page");

        WelcomePage wp = new WelcomePage(driver);
        wp.getLoginLink().click();
	    test.log(Status.INFO, "login page displayed...");
	    test.addScreenCaptureFromBase64String(ts.getScreenshotAs(OutputType.BASE64), "Login Page");

	    LoginPage lp = new LoginPage(driver);
	    lp.getEmailTF().sendKeys(File_Utility.getProperty("email"));
	    lp.getPasswordTF().sendKeys(File_Utility.getProperty("password"));
	    lp.getLoginButton().click();
	    test.log(Status.PASS, "user logged in successfully...");
	    
	    // Take the screenshot and attach into Report
	    String screenshot = ts.getScreenshotAs(OutputType.BASE64);
	    test.addScreenCaptureFromBase64String(screenshot, "Home Page");
	    
	    report.flush();
	    driver.quit();
	    }
}
