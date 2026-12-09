package Learning_TestNG;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class DependsOnMethods_Attribute {
	@Test(dependsOnMethods= "registerTest")
	public void loginTest() {
		Reporter.log("Login Test Case Pass...", true);
	}
	
	@Test
	public void registerTest() {
		Reporter.log("register Test Case Pass...", true);
	}
	
	@Test(dependsOnMethods = {"loginTest","registerTest"})
	public void searchTest() {
		Reporter.log("search Test Case Pass...", true);
	}
	
	@Test(dependsOnMethods = {"searchTest","loginTest","register.Test"})
	public void purchaseTest() {
		Reporter.log("purchase Test Case Pass...", true);
	}
}
