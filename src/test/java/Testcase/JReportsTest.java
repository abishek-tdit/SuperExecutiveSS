package Testcase;

import Base.Baseclass;
import Pageclass.JReports.AGroupMaterialSummaryByInvoice;
import Pageclass.JReports.BOrderSummary;
import Pageclass.JReports.COverallSummary;
import Pageclass.JReports.DServiceLevelAnalysis;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

public class JReportsTest extends Baseclass {

    @Test(priority = 30, description = "Verify creating a new Group Material Summary By Invoice works correctly")
    public void createGroupMaterialSummaryByInvoiceTest() throws InterruptedException {
        AGroupMaterialSummaryByInvoice createGroupMaterialSummaryByInvoice = new AGroupMaterialSummaryByInvoice((WebDriver) driver);
        createGroupMaterialSummaryByInvoice.createGroupMaterialSummaryByInvoice();
    }
    @Test(priority = 31, description = "Verify creating a new Order Summary works correctly")
    public void createOrderSummaryTest() throws InterruptedException {
        BOrderSummary createOrderSummary = new BOrderSummary((WebDriver) driver);
        createOrderSummary.createOrderSummary();
    }
    @Test(priority = 32, description = "Verify creating a new Overall Summary works correctly")
    public void createOverallSummaryTest() throws InterruptedException {
        COverallSummary createOverallSummary = new COverallSummary((WebDriver) driver);
        createOverallSummary.createOverallSummary();
    }
    @Test(priority = 33, description = "Verify creating a new Service Level Analysis works correctly")
    public void createServiceLevelAnalysisTest() throws InterruptedException {
        DServiceLevelAnalysis createServiceLevelAnalysis = new DServiceLevelAnalysis((WebDriver) driver);
        createServiceLevelAnalysis.createServiceLevelAnalysis();
    }
}
