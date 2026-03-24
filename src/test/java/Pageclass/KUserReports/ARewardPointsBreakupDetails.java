package Pageclass.KUserReports;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ARewardPointsBreakupDetails extends Baseclass {
    private final WebDriver driver;
    private final Utility util;

    // LOCATORS

    private final By userReportsPackage = By.xpath("//span[normalize-space()='User Reports']");
    private final By rewardPointsBreakupDetailsWrapper = By.xpath("//span[normalize-space()='Reward Points Breakup Details']");

    private final By SARFromDropdown = By.xpath("//span[@aria-label='SAR']");
    private final By selectSARFromDropdown = By.xpath("//span[normalize-space()='SAR']");

    private final By enterUserId = By.xpath("//input[@placeholder='Enter User ID']");
    private final By enterPhoneNumber = By.xpath("//input[@placeholder='Enter Phone Number']");

    private final By clickSearch = By.xpath("//button[normalize-space()='Search']");

    // CONSTRUCTOR
    public ARewardPointsBreakupDetails(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

    //  METHOD
    public void createRewardPointsBreakupDetails() throws InterruptedException {
        Thread.sleep(3000);
        util.click(userReportsPackage);
        Thread.sleep(3000);
        util.click(rewardPointsBreakupDetailsWrapper);
        Thread.sleep(3000);

        util.click(SARFromDropdown);
        util.delay();
        util.click(selectSARFromDropdown);

        util.delay();
        util.sendKeys(enterUserId, "54318");
        util.delay();
        util.sendKeys(enterPhoneNumber, "0581693555");

        util.click(clickSearch);
        util.delay();
    }
}
