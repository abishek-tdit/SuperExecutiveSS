package Base;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager extends Baseclass{

    private static ExtentReports extent;

    public static ExtentReports getExtent() {

        if (extent == null) {
            String reportPath = System.getProperty("user.dir")
                    + "/test-output/ExtentReport/AutomationReport.html";

            ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
            spark.config().setReportName("Automation Test Report");
            spark.config().setDocumentTitle("Extent Report");

            extent = new ExtentReports();
            extent.attachReporter(spark);
        }

        return extent;
    }
}
