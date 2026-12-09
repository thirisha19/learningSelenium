package Select_Class;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Multi_Select_Dropdown {
	public static void main(String[] args) throws Exception{
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://selenium08.blogspot.com/2019/11/dropdown.html");
		Thread.sleep(2000);
		
		WebElement dropdown = driver.findElement(By.name("Month"));

		Select sel = new Select(dropdown);

		sel.selectByIndex(11);

		sel.selectByValue("Feb");

		sel.selectByVisibleText("July");

		sel.selectByContainsVisibleText("Sept");
		
//		Operational Methods		

		//Fetch all options as 1-1 element
		List <WebElement> allOptions = sel.getOptions();

		for (WebElement option: allOptions) {
			System.out.println(option.getText());
			System.out.println("====================");
		}

		//Fetch all selected options
		List<WebElement> selectedOptions = sel.getAllSelectedOptions();

		for (WebElement option: selectedOptions) {
			System.out.println(option.getText());
			System.out.println("==================== ");
		}

		//Fetch 1st selected option
		WebElement option = sel.getFirstSelectedOption();

		System.out.println(option.getText());

		System.out.println("======================== ");

		//Fetch all options as 1 WebElement
		WebElement element = sel.getWrappedElement();

		System.out.println(element.getText());

		//De-select the selected options
		if (sel.isMultiple()) {
		// sel.deselectByValue("July");
		// sel.deselectByIndex(2);
		// sel.deselectByVisibleText("September");
		// sel.deSelectByContainsVisibleText("Novem");
		sel.deselectAll();
	}
}
}