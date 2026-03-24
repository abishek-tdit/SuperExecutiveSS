package Testcase;

import Base.Baseclass;
import Pageclass.DCollectionCenter.ACollectorToCollectionCenterStatus;
import Pageclass.DCollectionCenter.BDirectRequestStatus;
import Pageclass.DCollectionCenter.CCollectionCenterScoreCard;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

public class DCollectionCenterTest extends Baseclass {

    @Test(priority = 13, description = "Verify creating a new Collector To Collection Center Status works correctly")
    public void createCollectorToCollectionCenterStatusTest() throws InterruptedException {
        ACollectorToCollectionCenterStatus createCollectorToCollectionCenterStatus = new ACollectorToCollectionCenterStatus((WebDriver) driver);
        createCollectorToCollectionCenterStatus.createCollectorToCollectionCenterStatus();
    }
    @Test(priority = 14, description = "Verify creating a new Direct Request Status works correctly")
    public void createDirectRequestStatusTest() throws InterruptedException {
        BDirectRequestStatus createDirectRequestStatus = new BDirectRequestStatus((WebDriver) driver);
        createDirectRequestStatus.createDirectRequestStatus();
    }
    @Test(priority = 15, description = "Verify creating a new Collection Center ScoreCard works correctly")
    public void createCollectionCenterScoreCardTest() throws InterruptedException {
        CCollectionCenterScoreCard createCollectionCenterScoreCard = new CCollectionCenterScoreCard((WebDriver) driver);
        createCollectionCenterScoreCard.createCollectionCenterScoreCard();
    }
}