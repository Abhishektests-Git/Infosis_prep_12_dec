package base;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Locatable;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utils.ConfigLoader;

public class BasePage {
	protected WebDriverWait wait;
	protected WebDriver driver;

	public BasePage(WebDriver driver) {
		this.driver = driver;
		int timeout = Integer.parseInt(ConfigLoader.getProperty("explicitWait"));
		wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
	}

	public WebElement waitForVisiblity(By locator) {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}
	
	public WebElement  waitForClickability(By locator) {
		return wait.until(ExpectedConditions.elementToBeClickable(locator));
	}
	
	public void click(By locator) {
		waitForClickability(locator).click();
	}
	
	public void type(By locator,String text) {
		WebElement textBox= waitForVisiblity(locator);
		textBox.clear();
		textBox.sendKeys(text);
	}
	
	public String getTextCont(By locactor) {
		return waitForVisiblity(locactor).getText();
	}
}
