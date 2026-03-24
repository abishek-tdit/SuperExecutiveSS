package Testcase;

import Base.Baseclass;
import Pageclass.IGeographicHeatMap.AByRequests;
import Pageclass.IGeographicHeatMap.BByLocation;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

public class IGeographicHeatMapTest extends Baseclass {

    @Test(priority = 28, description = "Verify creating a new  By Requests  works correctly")
    public void createByRequestsTest() throws InterruptedException {
        AByRequests createByRequests = new AByRequests((WebDriver) driver);
        createByRequests.createByRequests();
    }

    @Test(priority = 29, description = "Verify creating a new  By Location  works correctly")
    public void createByLocationTest() throws InterruptedException {
        BByLocation createByLocation = new BByLocation((WebDriver) driver);
        createByLocation.createByLocation();
    }
}