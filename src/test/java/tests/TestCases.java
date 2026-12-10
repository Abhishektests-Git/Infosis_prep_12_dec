package tests;
import org.testng.annotations.Test;

import base.BaseClass;

public class TestCases extends BaseClass{
	@Test
	public void firstTest() {
		System.out.println("FIRST TEST");
		System.out.println(getDriver().getTitle());
	}
}
