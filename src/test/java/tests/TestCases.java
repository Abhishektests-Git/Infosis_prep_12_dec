package tests;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;
import pages.LandingPage;

public class TestCases extends BaseClass{
	@Test
	public void firstTest() {
		System.out.println("FIRST TEST");
		System.out.println(getDriver().getTitle());
		LandingPage landingPage=new LandingPage(getDriver());
		List<String> allProducts= landingPage.getDisplayProductNames();
		System.out.println(allProducts.toString());
//		System.out.println(allProducts.size());
		Assert.assertEquals(allProducts.size(), "30");;
	}
}
