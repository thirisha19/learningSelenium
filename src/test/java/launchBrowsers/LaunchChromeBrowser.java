package launchBrowsers;

import org.openqa.selenium.chrome.ChromeDriver;

public class LaunchChromeBrowser {

    public static void main(String[] args) {

        // Set the path for driver executable file
        System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver-win64/chromedriver.exe");

        // To launch/open Chrome Browser
        new ChromeDriver();
    }
}
