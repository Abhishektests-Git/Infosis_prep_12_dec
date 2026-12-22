package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {
private static ExtentReports report;

public static synchronized ExtentReports getInstance() {
	if(report==null) {
	String reportPath=System.getProperty("user.dir")+"/reports/ExtentReports.html";
	ExtentSparkReporter spark=new ExtentSparkReporter(reportPath);
	spark.config().setDocumentTitle("Prep_1 Test Results");
	spark.config().setReportName("Prep_1 Automation Report");
	report=new ExtentReports();
	report.attachReporter(spark);
	report.setSystemInfo("Project", "Prep_1");
	report.setSystemInfo("browser",ConfigLoader.getProperty("browser"));
	}
	return report;
}


}
