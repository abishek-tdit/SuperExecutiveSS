package Pageclass.LBusinessModel;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AROOrder extends Baseclass {
    private final WebDriver driver;
    private final Utility util;

    // LOCATORS
    private final By businessModelPackage = By.xpath("//span[normalize-space()='Business Model']");
    private final By ROOrderWrapper = By.xpath("//span[normalize-space()='RO Order']");

    private final By requestorTypeDropdown = By.xpath("//span[@aria-label='Select Requestor Type']");
    private final By selectRequestorTypeFromDropdown = By.xpath("//span[normalize-space()='Domestic Requestor']");

    private final By startDateDropdown = By.xpath("//input[@id='startDate']");
    private final By previousMonthFeb = By.xpath("//button[@aria-label='Previous Month']");
    private final By previousMonthJan = By.xpath("//button[@aria-label='Previous Month']");
    private final By selectStartDateFromDropdown = By.xpath("//td[@aria-label='1']");

    private final By endDateDropdown = By.xpath("//input[@id='endDate']");
    private final By selectEndDateFromDropdown = By.xpath("//td[@aria-label='23']");

    private final By clickApply = By.xpath("//span[normalize-space()='Apply']");

    private final By countryDropdown = By.xpath("//label[normalize-space()='Country']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectCountryFromDropdown = By.xpath("//span[normalize-space()='Saudi Arabia']");

    private final By regionDropdown = By.xpath("//label[normalize-space()='Region']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectRegionDropdown = By.xpath("//span[normalize-space()='Eastern Region']");

    private final By projectDropdown = By.xpath("//label[normalize-space()='Project']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectProjectFromDropdown = By.xpath("//span[normalize-space()='AL Mashreq-Bqaiq']");

    private final By cityDropdown = By.xpath("//label[normalize-space()='City']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectCityFromDropdown = By.xpath("//span[normalize-space()='Bqaiq']");

    private final By viewRequestDetails = By.xpath("//tbody/tr[1]/td[1]/i[1]");

    private final By startDateDropdown1 = By.xpath("//input[@id='startDate']");
    private final By previousMonth1 = By.xpath("//button[@aria-label='Previous Month']");
    private final By selectStartDateFromDropdown1 = By.xpath("//td[@aria-label='1']");

    private final By endDateDropdown1 = By.xpath("//input[@id='endDate']");
    private final By selectEndDateFromDropdown1 = By.xpath("//td[@aria-label='17']");

    private final By clickApply1 = By.xpath("//span[normalize-space()='Apply']");

    private final By goBackFromRORequestDetails = By.xpath("//i[@class='pi pi-arrow-left text-white cursor-pointer']");

    // CONSTRUCTOR
    public AROOrder(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

    //  METHOD
    public void createROOrder() throws InterruptedException {
        Thread.sleep(3000);
        util.click(businessModelPackage);
        Thread.sleep(3000);
        util.click(ROOrderWrapper);

        util.click(requestorTypeDropdown);
        util.delay();
        util.click(selectRequestorTypeFromDropdown);

        util.click(startDateDropdown);
        util.click(previousMonthFeb);
        util.click(previousMonthJan);
        util.delay();
        util.click(selectStartDateFromDropdown);

        util.click(endDateDropdown);
        util.delay();
        util.click(selectEndDateFromDropdown);

        util.delay();
        util.click(clickApply);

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

        util.delay();
        util.click(viewRequestDetails);

        util.click(startDateDropdown1);
        util.click(previousMonth1);
        util.delay();
        util.click(selectStartDateFromDropdown1);

        util.click(endDateDropdown1);
        util.delay();
        util.click(selectEndDateFromDropdown1);

        util.delay();
        util.click(clickApply1);

        util.delay();
        util.click(goBackFromRORequestDetails);

    }
}
