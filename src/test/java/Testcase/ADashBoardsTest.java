package Testcase;

import Base.Baseclass;
import Pageclass.ADashBoards.*;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

public class ADashBoardsTest extends Baseclass {

    @Test(priority = 2, description = "Verify creating a new Registered Users works correctly")
    public void createRegisteredUsersTest() throws InterruptedException {
        ARegisteredUsers createRegisteredUsers = new ARegisteredUsers((WebDriver) driver);
        createRegisteredUsers.createRegisteredUsers();
    }
    @Test(priority = 3, description = "Verify creating a new Mobile Users works correctly")
    public void createMobileUsersTest() throws InterruptedException {
        BMobileUsers createMobileUsers = new BMobileUsers((WebDriver) driver);
        createMobileUsers.createMobileUsers();
    }
    @Test(priority = 4, description = "Verify creating a new Platform Health works correctly")
    public void createPlatformHealthTest() throws InterruptedException {
        CPlatformHealth createPlatformHealth = new CPlatformHealth((WebDriver) driver);
        createPlatformHealth.createPlatformHealth();
    }
    @Test(priority = 5, description = "Verify creating a new Growth Engagement works correctly")
    public void createGrowthEngagementTest() throws InterruptedException {
        DGrowthEngagement createGrowthEngagement = new DGrowthEngagement((WebDriver) driver);
        createGrowthEngagement.createGrowthEngagement();
    }
    @Test(priority = 6, description = "Verify creating a new Network Geographic Footprint works correctly")
    public void createNetworkGeographicFootprintTest() throws InterruptedException {
        ENetworkGeographicFootprint createNetworkGeographicFootprint = new ENetworkGeographicFootprint((WebDriver) driver);
        createNetworkGeographicFootprint.createNetworkGeographicFootprint();
    }
}
