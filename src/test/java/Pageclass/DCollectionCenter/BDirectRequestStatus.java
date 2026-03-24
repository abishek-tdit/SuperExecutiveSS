package Pageclass.DCollectionCenter;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BDirectRequestStatus extends Baseclass {
    private final WebDriver driver;
    private final Utility util;

    //DIRECT REQUEST STATUS LOCATORS
    private final By directRequestStatusWrapper = By.xpath("//span[normalize-space()='Direct Request Status']");

    private final By countryDropdown = By.xpath("//label[normalize-space()='Country']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectCountryFromDropdown = By.xpath("//span[normalize-space()='Saudi Arabia']");

    private final By regionDropdown = By.xpath("//label[normalize-space()='Region']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectRegionDropdown = By.xpath("//span[normalize-space()='Eastern Region']");

    private final By projectDropdown = By.xpath("//label[normalize-space()='Project']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectProjectFromDropdown = By.xpath("//span[normalize-space()='AL Mashreq-Bqaiq']");

    private final By cityDropdown = By.xpath("//label[normalize-space()='City']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectCityFromDropdown = By.xpath("//span[normalize-space()='Bqaiq']");

    private final By districtNameDropdown = By.xpath("//label[normalize-space()='District']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectDistrictFromDropdown = By.xpath("//span[normalize-space()='Ishbiliyah']");

    private final By startDateDropdown = By.xpath("//label[contains(normalize-space(),'Start Date')]/following::input[@type='text'][1]");
    private final By clickYear = By.xpath("//button[normalize-space()='2026']");
    private final By selectYear = By.xpath("//span[normalize-space()='2024']");
    private final By selectMonth = By.xpath("//span[normalize-space()='Jan']");
    private final By selectStartDateFromDropdown = By.xpath("//td[@aria-label='1']");

    private final By endDateDropdown = By.xpath("//label[contains(normalize-space(),'End Date')]/following::input[@type='text'][1]");
    private final By selectEndDateFromDropdown = By.xpath("//td[@aria-label='23']");

    private final By clickSearch = By.xpath("//span[normalize-space()='Search']");

    private final By enterDoNo = By.xpath("//input[@placeholder='DO No:']");
    private final By enterRoNo = By.xpath("//input[@placeholder='RO No:']");
    private final By enterRequestorName = By.xpath("//input[@placeholder='Requestor Name:']");
    private final By clickSearch1 = By.xpath("//span[normalize-space()='Search']");

    // CONSTRUCTOR
    public BDirectRequestStatus(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

    //  METHOD TO CREATE DIRECT REQUEST STATUS
    public void createDirectRequestStatus() throws InterruptedException {

        Thread.sleep(3000);
        util.click(directRequestStatusWrapper);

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

        util.click(districtNameDropdown);
        util.delay();
        util.click(selectDistrictFromDropdown);

        util.click(startDateDropdown);
        util.click(clickYear);
        util.click(selectYear);
        util.click(selectMonth);
        util.delay();
        util.click(selectStartDateFromDropdown);

        util.click(endDateDropdown);
        util.delay();
        util.click(selectEndDateFromDropdown);

        util.delay();
        util.click(clickSearch);

        util.delay();
        util.sendKeys(enterDoNo, "AB-INV-900");
        util.sendKeys(enterRoNo, "AB-RQ-1889");
        util.sendKeys(enterRequestorName, "jaugander");

        util.delay();
        util.click(clickSearch1);
        util.delay();
    }
}



