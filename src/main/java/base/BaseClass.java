package base;

import static org.testng.Assert.assertThrows;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.ConfigLoader;

public class BaseClass {
	private static ThreadLocal<WebDriver> threadDriver = new ThreadLocal<WebDriver>();

	protected WebDriver getDriver() {
		return threadDriver.get();
	}

	@BeforeMethod(alwaysRun = true)
	public void setupClass() {
		String browser = ConfigLoader.getProperty("browser");
		WebDriver localDriver;
		if (browser.equalsIgnoreCase("chrome")) {
			localDriver = new ChromeDriver();
		} else {
			throw new IllegalStateException("browser name not valid");
		}
		threadDriver.set(localDriver);
		getDriver().manage().window().maximize();
		getDriver().get(ConfigLoader.getProperty("appURL"));
	}

	@AfterMethod(alwaysRun = true)
	public void tearDown() {
		if(getDriver()!=null) {
			getDriver().quit();
			threadDriver.remove();
		}
	}
}
