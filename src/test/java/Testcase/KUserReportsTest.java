package Testcase;

import Base.Baseclass;
import Pageclass.KUserReports.*;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

public class KUserReportsTest extends Baseclass {

    @Test(priority = 34, description = "Verify creating a new Reward Points Breakup Details works correctly")
    public void createRewardPointsBreakupDetailsTest() throws InterruptedException {
        ARewardPointsBreakupDetails createRewardPointsBreakupDetails = new ARewardPointsBreakupDetails((WebDriver) driver);
        createRewardPointsBreakupDetails.createRewardPointsBreakupDetails();
    }
    @Test(priority = 35, description = "Verify creating a new Completed Orders works correctly")
    public void createCompletedOrdersTest() throws InterruptedException {
        BCompletedOrders createCompletedOrders = new BCompletedOrders((WebDriver) driver);
        createCompletedOrders.createCompletedOrders();
    }
    @Test(priority = 36, description = "Verify creating a new Idle Requestors works correctly")
    public void createIdleRequestorsTest() throws InterruptedException {
        CIdleRequestors createIdleRequestors = new CIdleRequestors((WebDriver) driver);
        createIdleRequestors.createIdleRequestors();
    }
    @Test(priority = 37, description = "Verify creating a new Users Summary works correctly")
    public void createUsersSummaryTest() throws InterruptedException {
        DUsersSummary createUsersSummary = new DUsersSummary((WebDriver) driver);
        createUsersSummary.createUsersSummary();
    }
    @Test(priority = 38, description = "Verify creating a new Requestor Performance works correctly")
    public void createRequestorPerformanceTest() throws InterruptedException {
        ERequestorPerformance createRequestorPerformance = new ERequestorPerformance((WebDriver) driver);
        createRequestorPerformance.createRequestorPerformance();
    }
    @Test(priority = 39, description = "Verify creating a new User Activity works correctly")
    public void createUserActivityTest() throws InterruptedException {
        FUserActivity createUserActivity = new FUserActivity((WebDriver) driver);
        createUserActivity.createUserActivity();
    }
    @Test(priority = 40, description = "Verify creating a new Idle User Analysis works correctly")
    public void createIdleUserAnalysisTest() throws InterruptedException {
        GIdleUserAnalysis createIdleUserAnalysis = new GIdleUserAnalysis((WebDriver) driver);
        createIdleUserAnalysis.createIdleUserAnalysis();
    }
}