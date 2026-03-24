package Testcase;

import Base.Baseclass;
import Pageclass.FRedemption.APartnerReward;
import Pageclass.FRedemption.BCashReward;
import Pageclass.FRedemption.CRedemptionReport;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

public class FRedemptionTest extends Baseclass {

    @Test(priority = 19, description = "Verify creating a new Partner Reward works correctly")
    public void createPartnerRewardTest() throws InterruptedException {
        APartnerReward createPartnerReward = new APartnerReward((WebDriver) driver);
        createPartnerReward.createPartnerReward();
    }
    @Test(priority = 20, description = "Verify creating a new Cash Reward works correctly")
    public void createCashRewardTest() throws InterruptedException {
        BCashReward createCashReward = new BCashReward((WebDriver) driver);
        createCashReward.createCashReward();
    }
    @Test(priority = 21, description = "Verify creating a new Redemption Report works correctly")
    public void createRedemptionReportTest() throws InterruptedException {
        CRedemptionReport createRedemptionReports = new CRedemptionReport((WebDriver) driver);
        createRedemptionReports.createRedemptionReports();
    }
}
