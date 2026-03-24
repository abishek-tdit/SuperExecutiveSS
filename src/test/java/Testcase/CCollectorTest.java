package Testcase;

import Base.Baseclass;
import Pageclass.CCollector.*;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

public class CCollectorTest extends Baseclass {

    @Test(priority = 8, description = "Verify creating a new Performance ScoreCard  works correctly")
    public void createPerformanceScoreCardTest() throws InterruptedException {
        APerformanceScoreCard createPerformanceScoreCard = new APerformanceScoreCard((WebDriver) driver);
        createPerformanceScoreCard.createPerformanceScoreCard();
    }
    @Test(priority = 9, description = "Verify creating a new Collector Calendar  works correctly")
    public void createCollectorCalendarTest() throws InterruptedException {
        BCollectorCalendar createCollectorCalendar = new BCollectorCalendar((WebDriver) driver);
        createCollectorCalendar.createCollectorCalendar();
    }
    @Test(priority = 10, description = "Verify creating a new Collector Invoice Summary  works correctly")
    public void createCollectorInvoiceSummaryTest() throws InterruptedException {
        CCollectorInvoiceSummary createCollectorInvoiceSummary = new CCollectorInvoiceSummary((WebDriver) driver);
        createCollectorInvoiceSummary.createCollectorInvoiceSummary();
    }
    @Test(priority = 11, description = "Verify creating a new Collector Live Tracking works correctly")
    public void createCollectorLiveTrackingTest() throws InterruptedException {
        DCollectorLiveTracking createCollectorLiveTracking = new DCollectorLiveTracking((WebDriver) driver);
        createCollectorLiveTracking.createCollectorLiveTracking();
    }
    @Test(priority = 12, description = "Verify creating a new Requestor To Collector Status  works correctly")
    public void createRequestorToCollectorStatusTest() throws InterruptedException {
        ERequestorToCollectorStatus createRequestorToCollectorStatus = new ERequestorToCollectorStatus((WebDriver) driver);
        createRequestorToCollectorStatus.createRequestorToCollectorStatus();
    }
}