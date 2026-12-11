package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import base.BasePage;

public class LandingPage extends BasePage{
//	WebDriver driver;
	public LandingPage(WebDriver driver) {
		super(driver);
	}
	private By searchBox=By.cssSelector("input.search-keyword");
	private By productList=By.cssSelector("h4.product-name");
	
	public void searchProduct(String productName) {
		type(searchBox, productName);
	}
	
	public List<String> getDisplayProductNames(){
		List<WebElement> allProductsWebElement=wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(productList));
		List<String> productNames= allProductsWebElement.stream().map(s->s.getText()).toList();
		return productNames;
	}
	
}
