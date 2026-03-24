package Pageclass.FRedemption;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CRedemptionReport extends Baseclass {
    private final WebDriver driver;
    private final Utility util;

    // LOCATORS

    private final By redemptionReportWrapper = By.xpath("//span[normalize-space()='Redemption Report']");

    private final By countryDropdown = By.xpath("//label[normalize-space()='Country']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectCountryFromDropdown = By.xpath("//span[normalize-space()='Saudi Arabia']");

    private final By regionDropdown = By.xpath("//label[normalize-space()='Region']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectRegionDropdown = By.xpath("//span[normalize-space()='Eastern Region']");

    private final By projectDropdown = By.xpath("//label[normalize-space()='Project']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectProjectFromDropdown = By.xpath("//span[normalize-space()='AL Mashreq-Bqaiq']");

    private final By cityDropdown = By.xpath("//label[normalize-space()='City']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectCityFromDropdown = By.xpath("//span[normalize-space()='Bqaiq']");

    private final By clickStartDate = By.xpath("//input[@id='startDate']");
    private final By selectStartDate = By.xpath("//td[@aria-label='1']");
    private final By clickEndDate = By.xpath("//input[@id='endDate']");
    private final By selectEndDate = By.xpath("//td[@aria-label='23']");

    private final By clickApply = By.xpath("//span[normalize-space()='Apply']");

    private final By SARFromDropdown = By.xpath("//span[@aria-label='SAR']");
    private final By selectSARFromDropdown = By.xpath("//span[normalize-space()='SAR']");

    // CONSTRUCTOR
    public CRedemptionReport(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

    //  METHOD
    public void createRedemptionReports() throws InterruptedException {

        Thread.sleep(3000);
        util.click(redemptionReportWrapper);

        util.click(countryDropdown);
        util.delay();
        util.click(selectCountryFromDropdown);

        util.click(regionDropdown);
        util.delay();
        util.click(selectRegionDropdown);

        util.click(projectDropdown);
        util.delay();
        util.click(selectProjectFromDropdown);


        util.click(cityDropdown);
        util.delay();
        util.click(selectCityFromDropdown);


        util.click(clickStartDate);
        util.delay();
        util.click(selectStartDate);
        util.delay();
        util.click(clickEndDate);
        util.delay();
        util.click(selectEndDate);

        util.delay();
        util.click(clickApply);

        util.click(SARFromDropdown);
        util.delay();
        util.click(selectSARFromDropdown);

    }
}
