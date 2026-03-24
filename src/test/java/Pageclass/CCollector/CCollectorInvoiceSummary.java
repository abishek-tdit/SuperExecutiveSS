package Pageclass.CCollector;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CCollectorInvoiceSummary extends Baseclass {
    private final WebDriver driver;
    private final Utility util;

    // LOCATORS
    private final By collectorInvoiceSummaryWrapper = By.xpath("//span[normalize-space()='Collector - Invoice Summary']");

    private final By SARFromDropdown = By.xpath("//span[@aria-label='SAR']");
    private final By selectSARFromDropdown = By.xpath("//span[normalize-space()='SAR']");

    private final By countryDropdown = By.xpath("//label[normalize-space()='Country']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectCountryFromDropdown = By.xpath("//span[normalize-space()='Saudi Arabia']");

    private final By regionDropdown = By.xpath("//label[normalize-space()='Region']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectRegionFromDropdown = By.xpath("//span[normalize-space()='Eastern Region']");

    private final By projectDropdown = By.xpath("//label[normalize-space()='Project']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectProjectFromDropdown = By.xpath("//span[normalize-space()='AL Mashreq-Bqaiq']");

    private final By cityDropdown = By.xpath("//label[normalize-space()='City']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectCityFromDropdown = By.xpath("//span[normalize-space()='Bqaiq']");

    private final By enterCollectorId = By.xpath("//input[@placeholder='Collector ID']");
    private final By clickSearch = By.xpath("//button[normalize-space()='Search']");

    private final By clickView = By.xpath("//i[@class='pi pi-eye cursor-pointer text-primary']");

    private final By enterDONo = By.xpath("//input[@placeholder='DO No.']");

    private final By startDateDropdown = By.xpath("//label[normalize-space()='Start Date:']/following-sibling::p-calendar//input");

    private final By previousMonthFeb = By.xpath("//button[@aria-label='Previous Month']");
    private final By previousMonthJan = By.xpath("//button[@aria-label='Previous Month']");
    private final By previousMonthDec = By.xpath("//button[@aria-label='Previous Month']");
    private final By previousMonthNov = By.xpath("//button[@aria-label='Previous Month']");
    private final By selectStartDateFromDropdown = By.xpath("//td[@aria-label='1']");

    private final By endDateDropdown = By.xpath("//label[normalize-space()='End Date:']/following-sibling::p-calendar//input");
    private final By selectEndDateFromDropdown = By.xpath("//td[@aria-label='23']");
    private final By clickSearch1 = By.xpath("//button[normalize-space()='Search']");

    private final By clickView1 = By.xpath("//i[@class='pi pi-eye cursor-pointer text-primary']");
    private final By enterROID = By.xpath("//input[@placeholder='RO ID']");

    private final By enterCreatedStartDate = By.xpath("//input[@id='startDate']");
    private final By enterCreatedEndDate = By.xpath("//input[@id='endDate']");
    private final By clickSearch3 = By.xpath("//button[normalize-space()='Search']");

    private final By clickView2 = By.xpath("//i[@class='pi pi-eye cursor-pointer text-primary']");

    private final By goBack1 = By.xpath("//span[normalize-space()='Back']");
    private final By goBack2 = By.xpath("//span[normalize-space()='Back']");
    private final By goBackDODetails = By.xpath("//i[@class='pi pi-arrow-left back-icons']");

    // CONSTRUCTOR
    public CCollectorInvoiceSummary(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

    //  METHOD FOR COLLECTOR INVOICE SUMMARY
    public void createCollectorInvoiceSummary() throws InterruptedException {

        Thread.sleep(3000);
        util.click(collectorInvoiceSummaryWrapper);

        util.click(SARFromDropdown);
        util.delay();
        util.click(selectSARFromDropdown);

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

        util.delay();
        util.sendKeys(enterCollectorId, "4574");
        util.delay();
        util.click(clickSearch);

        util.delay();
        util.click(clickView);
        util.delay();
        util.sendKeys(enterDONo, "AB-DO-9676");

        util.click(startDateDropdown);
        util.click(previousMonthFeb);
        util.click(previousMonthJan);
        util.click(previousMonthDec);
        util.click(previousMonthNov);
        util.delay();
        util.click(selectStartDateFromDropdown);

        util.click(endDateDropdown);
        util.delay();
        util.click(selectEndDateFromDropdown);
        util.delay();
        util.click(clickSearch1);

        util.delay();
        util.click(clickView1);

        util.delay();
        util.sendKeys(enterROID, "AB-RO-41155");

        util.delay();
        util.sendKeys(enterCreatedStartDate, "01-11-2025");
        util.delay();
        util.sendKeys(enterCreatedEndDate, "15-03-2026");
        util.delay();
        util.click(clickSearch3);
        util.delay();
        util.click(clickView2);
        util.delay();
        util.click(goBack1);
        util.delay();
        util.click(goBack2);
        util.delay();
        util.click(goBackDODetails);
    }
}



