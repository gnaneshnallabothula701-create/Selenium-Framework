package abstractComponentsUtilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportsConfig {
	
	public static ExtentReports createExtentReport() {
		
		String path = System.getProperty("user.dir")+"//reports//index.html";
		ExtentSparkReporter reporter = new ExtentSparkReporter(path);
		reporter.config().setReportName("Dummy Website Report Rahul Shetty Academy");
		reporter.config().setDocumentTitle("Selenium Framework Report");
		
		ExtentReports reports = new ExtentReports();
		reports.attachReporter(reporter);
		reports.setSystemInfo("Tester", "N Gnanesh");
		reports.setSystemInfo("Environment", "QA");
		
		return reports;	
	}

}
