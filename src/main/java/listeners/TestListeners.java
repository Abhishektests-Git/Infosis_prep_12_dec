package listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;

import base.BaseClass;
import utils.CaptureScreenshot;
import utils.ExtentManager;

public class TestListeners implements ITestListener {
	private ExtentReports report = ExtentManager.getInstance();
	private ThreadLocal<ExtentTest> test = new ThreadLocal<ExtentTest>();

	public void onTestStart(ITestResult result) {
		ExtentTest extentTest = report.createTest(result.getMethod().getMethodName());
		test.set(extentTest);
	}

	public void onTestSuccess(ITestResult result) {
		test.get().log(Status.PASS, result.getMethod().getMethodName() + "passed");
	}

	public void onTestFailure(ITestResult result) {
		test.get().log(Status.FAIL, result.getThrowable());
		String screenshotPath = CaptureScreenshot.capture(((BaseClass) result.getInstance()).getDriver(),
				result.getMethod().getMethodName());
		test.get().fail("screenshot on faliure",
				MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());

	}

	public void onTestSkipped(ITestResult result) {
		test.get().log(Status.SKIP, result.getMethod().getMethodName() + " got skipped");
	}
	
	public void onFinish(ITestContext context) {
		report.flush();
		test.remove();
	}


}
