package Pageclass.BRequestManagement;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ARequestSummary extends Baseclass {
    private final WebDriver driver;
    private final Utility util;

    // TOTAL REQUESTS LOCATORS
    private final By requestManagementPackage = By.xpath("//span[normalize-space()='Request Management']");
    private final By requestSummaryWrapper = By.xpath("//span[@class='submenu-label']");

    private final By countryDropdown = By.xpath("//label[normalize-space()='Country']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectCountryFromDropdown = By.xpath("//span[normalize-space()='Saudi Arabia']");

    private final By regionDropdown = By.xpath("//label[normalize-space()='Region']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectRegionFromDropdown = By.xpath("//span[normalize-space()='Eastern Region']");

    private final By projectDropdown = By.xpath("//label[normalize-space()='Project']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectProjectFromDropdown = By.xpath("//span[normalize-space()='AL Mashreq-Bqaiq']");

    private final By cityDropdown = By.xpath("//label[normalize-space()='City']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectCityFromDropdown = By.xpath("//span[normalize-space()='Bqaiq']");

    private final By districtNameDropdown = By.xpath("//label[normalize-space()='District']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectDistrictFromDropdown = By.xpath("//span[normalize-space()='Ishbiliyah']");

    private final By zoneDropdown = By.xpath("//label[normalize-space()='Zone']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectZoneFromDropdown = By.xpath("//span[normalize-space()='Ishbilliyah Zone1']");

    private final By clickAdvanceSearch = By.xpath("//chevronrighticon//*[local-name()='svg']");

    private final By statusDropdown = By.xpath("//span[@aria-controls='recordStatus_list']");
    private final By selectStatusFromDropdown = By.xpath("//span[normalize-space()='Completed']");

    private final By completedDetailsDropdown = By.xpath("//span[@role='combobox' and @aria-controls='completestatus_list']");
    private final By selectCompletedDetailsDropdown = By.xpath("//span[normalize-space()='OnTime']");

    private final By enterRequestNo = By.xpath("//input[@id='requestNumber']");
    private final By enterUserID = By.xpath("//input[@id='userId']");
    private final By enterRequestorName = By.xpath("//input[@placeholder='Requestor Name']");

    private final By requestTypeDropdown = By.xpath("//span[@aria-controls='recType_list']");
    private final By selectRequestTypeFromDropdown = By.xpath("//span[normalize-space()='All']");

    private final By requestorTypeDropdown = By.xpath("//span[@aria-controls='reqSubType_list']");
    private final By selectRequestorTypeFromDropdown = By.xpath("//span[normalize-space()='Corporate Requestor']");

    private final By startDateDropdown = By.xpath("//label[contains(normalize-space(),'Start Date')]/following::input[@type='text'][1]");
    private final By previousMonthFeb = By.xpath("//button[@aria-label='Previous Month']");
    private final By previousMonthJan = By.xpath("//button[@aria-label='Previous Month']");
    private final By selectStartDateFromDropdown = By.xpath("//td[@aria-label='1']");

    private final By endDateDropdown = By.xpath("//label[contains(normalize-space(),'End Date')]/following::input[@type='text'][1]");
    private final By selectEndDateFromDropdown = By.xpath("//td[@aria-label='23']");

    private final By enterCollectorId = By.xpath("//input[@id='collectorid']");
    private final By enterCollectorName = By.xpath("//input[@id='collectorname']");

    private final By clickSearch = By.xpath("//span[normalize-space()='Search']");

    private final By clickActionView = By.xpath("//i[contains(@class,'pi-eye')]");
    private final By closeRequestDetails = By.xpath("//div[contains(@class,'p-dialog-header')]//button");


    // CONSTRUCTOR
    public ARequestSummary(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

    //  METHOD FOR TOTAL REQUESTS
    public void createRequestSummary() throws InterruptedException {

        Thread.sleep(3000);
        util.click(requestManagementPackage);
        Thread.sleep(3000);
        util.click(requestSummaryWrapper);
        Thread.sleep(10000);

        util.click(countryDropdown);
        util.delay();
        util.click(selectCountryFromDropdown);
        Thread.sleep(3000);
        util.click(regionDropdown);
        util.delay();
        util.click(selectRegionFromDropdown);
        Thread.sleep(3000);
        util.click(projectDropdown);
        util.delay();
        util.click(selectProjectFromDropdown);
        Thread.sleep(3000);
        util.click(cityDropdown);
        util.delay();
        util.click(selectCityFromDropdown);
        Thread.sleep(3000);

        util.click(districtNameDropdown);
        util.delay();
        util.click(selectDistrictFromDropdown);
        Thread.sleep(3000);
        util.click(zoneDropdown);
        util.delay();
        util.click(selectZoneFromDropdown);

        util.click(clickAdvanceSearch);

        util.click(statusDropdown);
        util.delay();
        util.click(selectStatusFromDropdown);

        util.click(completedDetailsDropdown);
        util.delay();
        util.click(selectCompletedDetailsDropdown);

        util.delay();
        util.sendKeys(enterRequestNo, "AB-RO-46412");
        util.sendKeys(enterUserID, "812");
        util.sendKeys(enterRequestorName, "Juwel");
        Thread.sleep(3000);
        util.click(requestTypeDropdown);
        util.delay();
        util.click(selectRequestTypeFromDropdown);
        Thread.sleep(3000);
        util.click(requestorTypeDropdown);
        util.delay();
        util.click(selectRequestorTypeFromDropdown);
        Thread.sleep(3000);

        util.click(startDateDropdown);
        util.click(previousMonthFeb);
        util.click(previousMonthJan);
        util.delay();
        util.click(selectStartDateFromDropdown);

        util.click(endDateDropdown);
        util.delay();
        util.click(selectEndDateFromDropdown);

        util.sendKeys(enterCollectorId, "54301");
        util.sendKeys(enterCollectorName, "MD EMAM HOSEN");
        Thread.sleep(3000);
        util.click(clickSearch);
        Thread.sleep(5000);

//        Thread.sleep(6000);
//        util.click(clickActionView);
//        Thread.sleep(3000);
//        util.click(closeRequestDetails);
//        util.delay();
    }
}