package Learning_TestNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Priority_Attribute {
	@Test(priority = 2)
	public void loginTest() {
		Reporter.log("Login Test Case Pass...", true);
	}
	
	@Test(priority = 1)
	public void registerTest() {
		Reporter.log("register Test Case Pass...", true);
	}
	
	@Test(priority = 3)
	public void searchTest() {
		Reporter.log("search Test Case Pass...", true);
	}
	
	@Test(priority = 4)
	public void purchaseTest() {
		Reporter.log("purchase Test Case Pass...", true);
	}
}
