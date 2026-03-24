package Pageclass.EPayments;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AProformaInvoiceStatus extends Baseclass {
    private final WebDriver driver;
    private final Utility util;

    // LOCATORS

    private final By paymentsPackage = By.xpath("//span[normalize-space()='Payments']");
    private final By proformaInvoiceWrapper = By.xpath("//span[normalize-space()='Proforma Invoice Status']");

    private final By countryDropdown = By.xpath("//label[normalize-space()='Country']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectCountryFromDropdown = By.xpath("//span[normalize-space()='Saudi Arabia']");

    private final By regionDropdown = By.xpath("//label[normalize-space()='Region']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectRegionDropdown = By.xpath("//span[normalize-space()='Eastern Region']");

    private final By projectDropdown = By.xpath("//label[normalize-space()='Project']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectProjectFromDropdown = By.xpath("//span[normalize-space()='AL Mashreq-Bqaiq']");

    private final By startDateDropdown = By.xpath("//input[@placeholder='Start Date']");
    private final By selectStartDateFromDropdown = By.xpath("//td[@aria-label='1']");

    private final By endDateDropdown = By.xpath("//input[@placeholder='End Date']");
    private final By selectEndDateFromDropdown = By.xpath("//td[@aria-label='23']");

    private final By enterProformaInvoiceNo = By.xpath("//input[@id='invoiceNo']");
    private final By clickSearch = By.xpath("//button[normalize-space()='Search']");

    private final By clickActionViewPDF1 = By.xpath("//button[normalize-space()='View PDF']");
    private final By cancelViewPDF1 = By.xpath("//button[contains(@class,'p-dialog-header-close')]");

    private final By clickActionIRDetails = By.xpath("//button[normalize-space()='IR details']");
    private final By clickViewSummary = By.xpath("//button[normalize-space()='View Summary']");

    private final By goBackIR = By.xpath("//i[@class='pi pi-arrow-left']");
    private final By goBack = By.xpath("//i[@class='p-element pi pi-arrow-left back-icons']");

    private final By clickAcknowledged  = By.xpath("//button[normalize-space()='Acknowledged']");

    private final By clickActionViewPDF2 = By.xpath("//button[normalize-space()='View PDF']");
    private final By cancelViewPDF2 = By.xpath("//button[contains(@class,'p-dialog-header-close')]");

    // CONSTRUCTOR
    public AProformaInvoiceStatus(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

    //  METHOD
    public void createProformaInvoiceStatus() throws InterruptedException {

        Thread.sleep(3000);
        util.click(paymentsPackage);
        Thread.sleep(3000);
        util.click(proformaInvoiceWrapper);
        util.delay();
        util.click(countryDropdown);
        util.delay();
        util.click(selectCountryFromDropdown);
        util.delay();

        util.click(regionDropdown);
        util.delay();
        util.click(selectRegionDropdown);
        util.delay();

        util.click(projectDropdown);
        util.delay();
        util.click(selectProjectFromDropdown);
        util.delay();

        util.click(startDateDropdown);
        util.delay();
        util.click(selectStartDateFromDropdown);
        util.delay();

        util.click(endDateDropdown);
        util.delay();
        util.click(selectEndDateFromDropdown);
        util.delay();

        util.delay();
        util.sendKeys(enterProformaInvoiceNo, "55017");

        util.delay();
        util.click(clickSearch);
        Thread.sleep(4000);

//        util.click(clickActionViewPDF1);
//        Thread.sleep(5000);
//        util.click(cancelViewPDF1);
        util.delay();
        util.click(clickActionIRDetails);
        util.delay();
        util.click(clickViewSummary);

        util.click(goBackIR);
        util.delay();
        util.click(goBack);
        Thread.sleep(6000);

//        util.delay();
//        util.click(clickAcknowledged);
//        Thread.sleep(10000);
//
//        util.delay();
//        util.click(clickActionViewPDF2);
//        Thread.sleep(5000);
//        util.click(cancelViewPDF2);
    }
}

