package Pageclass.KUserReports;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BCompletedOrders extends Baseclass {
    private final WebDriver driver;
    private final Utility util;

    // LOCATORS

    private final By completedOrdersWrapper = By.xpath("//span[normalize-space()='Completed Orders']");

    private final By startDateDropdown = By.xpath("//input[@placeholder='Start Date']");
    private final By previousMonth = By.xpath("//button[@aria-label='Previous Month']");
    private final By selectStartDateFromDropdown = By.xpath("//td[@aria-label='1']");

    private final By endDateDropdown = By.xpath("//input[@placeholder='End Date']");
    private final By selectEndDateFromDropdown = By.xpath("//td[@aria-label='23']");

    private final By countryDropdown = By.xpath("//label[normalize-space()='Country']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectCountryFromDropdown = By.xpath("//span[normalize-space()='Saudi Arabia']");

    private final By regionDropdown = By.xpath("//label[normalize-space()='Region']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectRegionDropdown = By.xpath("//span[normalize-space()='Eastern Region']");

    private final By projectDropdown = By.xpath("//label[normalize-space()='Project']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectProjectFromDropdown = By.xpath("//span[normalize-space()='AL Mashreq-Bqaiq']");

    private final By cityDropdown = By.xpath("//label[normalize-space()='City']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectCityFromDropdown = By.xpath("//span[normalize-space()='Bqaiq']");

    private final By selectedFlowDropdown = By.xpath("//span[contains(@aria-label,'Select')]");
    private final By selectedFlowFromDropdown = By.xpath("//span[normalize-space()='By District']");

    private final By districtNameDropdown = By.xpath("//label[normalize-space()='District']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectDistrictFromDropdown = By.xpath("//span[normalize-space()='Ishbiliyah']");

    private final By zoneDropdown = By.xpath("//label[normalize-space()='Zone']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectZoneFromDropdown = By.xpath("//span[normalize-space()='Ishbilliyah Zone1']");

    private final By enterUserId = By.xpath("//input[@id='userId']");
    private final By enterPhoneNumber = By.xpath("//input[@placeholder='Search by Mobile Number']");

    // CONSTRUCTOR
    public BCompletedOrders(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

    //  METHOD
    public void createCompletedOrders() throws InterruptedException {
        Thread.sleep(3000);
        util.click(completedOrdersWrapper);

        util.click(startDateDropdown);
        util.click(previousMonth);
        util.delay();
        util.click(selectStartDateFromDropdown);

        util.click(endDateDropdown);
        util.delay();
        util.click(selectEndDateFromDropdown);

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

        util.click(selectedFlowDropdown);
        util.delay();
        util.click(selectedFlowFromDropdown);

        util.click(districtNameDropdown);
        util.delay();
        util.click(selectDistrictFromDropdown);

        util.click(zoneDropdown);
        util.delay();
        util.click(selectZoneFromDropdown);

        util.delay();
        util.sendKeys(enterUserId, "58807");
        util.sendKeys(enterPhoneNumber, "0500000574");
    }
}
