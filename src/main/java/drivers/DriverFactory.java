package drivers;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import config.ConfigReader;
import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverFactory {

	//Static because we want 1 driver instance 
	public static WebDriver driver;

	public static WebDriver initializeDriver()
	{	
		String browser = ConfigReader.getProperty("browser");

				if (browser.equalsIgnoreCase("Chrome")) {
					WebDriverManager.chromedriver().setup();
					driver = new ChromeDriver();
				}
		return driver;
	}

	public static void quitDriver() {
		if (driver!=null) {
			driver.quit();

		}
	}
}
