package Learning_TestNG;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class FirstTestNG_Class {
	@Test
	public void loginTest() {
		Reporter.log("Login Test Case Pass",true);
	}
	
	@Test
	public void registerTest() {
		Reporter.log("register Test Case Pass",true);
	}
	
}
