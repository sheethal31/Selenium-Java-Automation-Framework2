package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportUtils {

    public static ExtentReports getReportObject() {

        // Report output path
        String path = System.getProperty("user.dir") + "/reports/index.html";

        // Spark reporter setup
        ExtentSparkReporter reporter = new ExtentSparkReporter(path);
        reporter.config().setDocumentTitle("Automation Report");
        reporter.config().setReportName("Selenium Automation");

        // Attach reporter
        ExtentReports extent = new ExtentReports();
        extent.attachReporter(reporter);
        extent.setSystemInfo("Tester","Sheethal");

        return extent;
    }
}
