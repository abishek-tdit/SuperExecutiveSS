package Pageclass.FRedemption;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BCashReward extends Baseclass {
    private final WebDriver driver;
    private final Utility util;

    // LOCATORS

    private final By cashRewardWrapper = By.xpath("//span[normalize-space()='Cash Reward']");

    private final By countryDropdown = By.xpath("//label[normalize-space()='Country']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectCountryFromDropdown = By.xpath("//span[normalize-space()='Saudi Arabia']");

    private final By regionDropdown = By.xpath("//label[normalize-space()='Region']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectRegionDropdown = By.xpath("//span[normalize-space()='Eastern Region']");

    private final By projectDropdown = By.xpath("//label[normalize-space()='Project']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectProjectFromDropdown = By.xpath("//span[normalize-space()='AL Mashreq-Bqaiq']");

    private final By cityDropdown = By.xpath("//label[normalize-space()='City']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectCityFromDropdown = By.xpath("//span[normalize-space()='Bqaiq']");

    private final By enterUserID = By.xpath("//input[@placeholder='User ID']");

    private final By startDateDropdown = By.xpath("//label[contains(normalize-space(),'Start Date')]/following::input[@type='text'][1]");
    private final By previousMonthFeb = By.xpath("//button[@aria-label='Previous Month']");
    private final By selectStartDateFromDropdown = By.xpath("//td[@aria-label='1']");

    private final By endDateDropdown = By.xpath("//label[contains(normalize-space(),'End Date')]/following::input[@type='text'][1]");
    private final By selectEndDateFromDropdown = By.xpath("//td[@aria-label='23']");

    private final By clickSearch = By.xpath("//span[normalize-space()='Search']");
    // CONSTRUCTOR
    public BCashReward(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

    //  METHOD
    public void createCashReward() throws InterruptedException {

        Thread.sleep(3000);
        util.click(cashRewardWrapper);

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

        util.sendKeys(enterUserID, "58808");
        util.delay();

        util.click(startDateDropdown);
        util.click(previousMonthFeb);
        util.delay();
        util.click(selectStartDateFromDropdown);

        util.click(endDateDropdown);
        util.delay();
        util.click(selectEndDateFromDropdown);

        util.delay();
        util.click(clickSearch);

    }
}
