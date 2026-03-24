package Testcase;

import Base.Baseclass;
import Pageclass.LBusinessModel.*;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

public class LBusinessModelTest extends Baseclass {


    @Test(priority = 41, description = "Verify creating a new RO Order works correctly")
    public void createROOrderTest() throws InterruptedException {
        AROOrder createROOrder = new AROOrder((WebDriver) driver);
        createROOrder.createROOrder();
    }
    @Test(priority = 42, description = "Verify creating a new RO DO DD SO Orders works correctly")
    public void createRoDoDdSoOrdersTest() throws InterruptedException {
        BRoDoDdSoOrders createRoDoDdSoOrders = new BRoDoDdSoOrders((WebDriver) driver);
        createRoDoDdSoOrders.createRoDoDdSoOrders();
    }
    @Test(priority = 43, description = "Verify creating a new Delivery Orders works correctly")
    public void createDeliveryOrdersTest() throws InterruptedException {
        CDeliveryOrders createDeliveryOrders = new CDeliveryOrders((WebDriver) driver);
        createDeliveryOrders.createDeliveryOrders();
    }
    @Test(priority = 44, description = "Verify creating a new Direct Delivery Orders works correctly")
    public void createDirectDeliveryOrdersTest() throws InterruptedException {
        DDirectDeliveryOrders createDirectDeliveryOrders = new DDirectDeliveryOrders((WebDriver) driver);
        createDirectDeliveryOrders.createDirectDeliveryOrders();
    }
    @Test(priority = 45, description = "Verify creating a new Daily Summary Report works correctly")
    public void createDailySummaryReportTest() throws InterruptedException {
        EDailySummaryReport createDailySummaryReport = new EDailySummaryReport((WebDriver) driver);
        createDailySummaryReport.createDailySummaryReport();
    }
    @Test(priority = 46, description = "Verify creating a new Operational Quality Report works correctly")
    public void createOperationalQualityReportTest() throws InterruptedException {
        FOperationalQualityReport createOperationalQualityReport = new FOperationalQualityReport((WebDriver) driver);
        createOperationalQualityReport.createOperationalQualityReport();
    }
}