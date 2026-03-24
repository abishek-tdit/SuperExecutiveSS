package Testcase;

import Base.Baseclass;
import Pageclass.HMapViewer.AAllAreasMaps;
import Pageclass.HMapViewer.BDistrictsBoundaryMap;
import Pageclass.HMapViewer.CMapByRequest;
import Pageclass.HMapViewer.DRequestByLocation;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

public class HMapViewerTest extends Baseclass {

    @Test(priority = 24, description = "Verify creating a new  All Areas Maps  works correctly")
    public void createAllAreasMapsTest() throws InterruptedException {
        AAllAreasMaps createAllAreasMaps = new AAllAreasMaps((WebDriver) driver);
        createAllAreasMaps.createAllAreasMaps();
    }
    @Test(priority = 25, description = "Verify creating a new  Districts Boundary Map  works correctly")
    public void createDistrictsBoundaryMapTest() throws InterruptedException {
        BDistrictsBoundaryMap createDistrictsBoundaryMap = new BDistrictsBoundaryMap((WebDriver) driver);
        createDistrictsBoundaryMap.createDistrictsBoundaryMap();
    }
    @Test(priority = 26, description = "Verify creating a new  Map By Request  works correctly")
    public void createMapByRequestTest() throws InterruptedException {
        CMapByRequest createMapByRequest = new CMapByRequest((WebDriver) driver);
        createMapByRequest.createMapByRequest();
    }
    @Test(priority = 27, description = "Verify creating a new  Request By Location  works correctly")
    public void createRequestByLocationTest() throws InterruptedException {
        DRequestByLocation createRequestByLocation = new DRequestByLocation((WebDriver) driver);
        createRequestByLocation.createRequestByLocation();
    }
}