package Pageclass.GPOSStore;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BPOSVoucherDetails extends Baseclass {
    private final WebDriver driver;
    private final Utility util;

    // LOCATORS
    private final By POSVoucherDetailsWrapper = By.xpath("//span[normalize-space()='POS Voucher Details']");

    private final By countryDropdown = By.xpath("//label[normalize-space()='Country']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectCountryFromDropdown = By.xpath("//span[normalize-space()='Saudi Arabia']");

    private final By regionDropdown = By.xpath("//label[normalize-space()='Region']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectRegionFromDropdown = By.xpath("//span[normalize-space()='Eastern Region']");

    private final By projectDropdown = By.xpath("//label[normalize-space()='Project']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectProjectFromDropdown = By.xpath("//span[normalize-space()='AL Mashreq-Bqaiq']");

    private final By cityDropdown = By.xpath("//label[normalize-space()='City']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectCityFromDropdown = By.xpath("//span[normalize-space()='Bqaiq']");

    private final By storeNameDropdown = By.xpath("//label[normalize-space()='Store Name']/following::span[@role='combobox'][1]");
    private final By selectStoreNameFromDropdown = By.xpath("//span[normalize-space()='Saudi Store']");

    private final By POSMachineNameDropdown = By.xpath("//label[normalize-space()='POS Machine Name']/following::span[@role='combobox'][1]");
    private final By selectPOSMachineNameDropdown = By.xpath("//span[normalize-space()='BqaiqPos']");

    private final By enterRequestorName = By.xpath("//input[@placeholder='Requestor Name']");
    private final By enterRequestorMobileNo = By.xpath("//input[@placeholder='Requestor Mobile No']");
    private final By enterVoucherID = By.xpath("//input[@placeholder='Voucher ID']");

    private final By startDateDropdown = By.xpath("//label[contains(normalize-space(),'Start Date')]/following::input[@type='text'][1]");
    private final By previousMonthFeb = By.xpath("//button[@aria-label='Previous Month']");
    private final By selectStartDateFromDropdown = By.xpath("//td[@aria-label='1']");

    private final By endDateDropdown = By.xpath("//label[contains(normalize-space(),'End Date')]/following::input[@type='text'][1]");
    private final By selectEndDateFromDropdown = By.xpath("//td[@aria-label='23']");

    private final By SARDropdown = By.xpath("//span[contains(@aria-label,'SAR')]");
    private final By selectSARFromDropdown = By.xpath("//span[@class='ng-star-inserted'][normalize-space()='SAR']");

    private final By clickSearch = By.xpath("//span[normalize-space()='Search']");

    // CONSTRUCTOR
    public BPOSVoucherDetails(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

    //  METHOD
    public void createPOSVoucherDetails() throws InterruptedException {

        Thread.sleep(3000);
        util.click(POSVoucherDetailsWrapper);

        util.click(countryDropdown);
        util.delay();
        util.click(selectCountryFromDropdown);

        util.click(regionDropdown);
        util.delay();
        util.click(selectRegionFromDropdown);

        util.click(projectDropdown);
        util.delay();
        util.click(selectProjectFromDropdown);

        util.click(cityDropdown);
        util.delay();
        util.click(selectCityFromDropdown);

        util.click(storeNameDropdown);
        util.delay();
        util.click(selectStoreNameFromDropdown);

        util.click(POSMachineNameDropdown);
        util.delay();
        util.click(selectPOSMachineNameDropdown);

        util.sendKeys(enterRequestorName, "Test");
        util.sendKeys(enterRequestorMobileNo, "0500007788");
        util.sendKeys(enterVoucherID, "38");

        util.click(startDateDropdown);
//        util.click(previousMonthFeb);
        util.delay();
        util.click(selectStartDateFromDropdown);

        util.click(endDateDropdown);
        util.delay();
        util.click(selectEndDateFromDropdown);

        util.click(SARDropdown);
        util.delay();
        util.click(selectSARFromDropdown);

        util.delay();
        util.click(clickSearch);

    }
}


