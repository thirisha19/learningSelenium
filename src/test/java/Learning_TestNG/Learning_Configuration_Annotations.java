package Learning_TestNG;

import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations. AfterMethod;
import org.testng.annotations. AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations. BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Learning_Configuration_Annotations {
	@Test(priority = 1)
	public void searchProduct() {
		Reporter.log("Product Searched Successfully...", true);
	}

	@Test(priority = 2)
	public void AddToCart() {
		Reporter.log("Product Added Into Cart Successfully...", true);
	}

	@Test(priority = 3)
	public void PurchaseProduct() {
		Reporter.log("Order Placed Successfully...", true);
	}

	@BeforeSuite
	public void beforeSuite() {
		Reporter.log("Report Generation Started", true);
	}

	@AfterSuite
	public void afterSuite() {
		Reporter.log("Report Saved", true);
	}

	@BeforeTest

	public void beforeTest() {
		Reporter.log("Connected With Data Base", true);
	}

	@AfterTest
	public void afterTest() {
		Reporter.log("Connection With Data Base is Closed", true);
	}

	@BeforeClass
	public void beforeClass() {
		Reporter.log("Browser Launched", true);
	}

	@AfterClass
	public void afterClass() {
		Reporter.log("Browser Closed", true);
	}

	@BeforeMethod
	public void beforeMethod() {
		Reporter.log("User Logged In", true);
	}

	@AfterMethod
	public void afterMethod() {
		Reporter.log("User Logged Out", true);
	}
}
