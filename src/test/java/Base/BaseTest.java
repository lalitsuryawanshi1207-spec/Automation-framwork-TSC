package Base;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import FactoryUtility.DriverFactory;

public class BaseTest {

	public static WebDriver driver;
	static String url="https://unogeeks.com/selenium-easy-test/";
	
	@BeforeMethod
	public void setup() {
		driver= DriverFactory.init("chrome");
		driver.get(url);
	}
	
	@AfterMethod
	public void tearDown() { 
		driver.quit();
	}
}
